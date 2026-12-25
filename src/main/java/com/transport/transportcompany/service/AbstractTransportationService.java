package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.error.EmployeeErrors;
import com.transport.transportcompany.common.error.TransportationServiceErrors;
import com.transport.transportcompany.common.error.VehicleErrors;
import com.transport.transportcompany.dto.transportationService.CreateTransportationRequest;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.TransportationService;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.TransportationServiceRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.security.CurrentUserProvider;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.TransportationServiceOperations;
import org.springframework.transaction.annotation.Transactional;
import com.transport.transportcompany.common.Error;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

@Transactional(readOnly = true)
public abstract class AbstractTransportationService<
        E extends TransportationService,
        C extends CreateTransportationRequest,
        U,
        R>implements TransportationServiceOperations<C, U, R> {
    private final VehicleRepository vehicleRepository;

    private final EmployeeRepository employeeRepository;

    private final CurrentUserProvider currentUserProvider;

    private final TransportationServiceRepository<E> repository;

    private final Function<E, R> toResponse;

    private final CreateOperationImpl<
                E, UUID,
                TransportationServiceCreationContext<C>,
                R> creator;

    private final DeleteOperationImpl<E, UUID> deleteOperation;

    private final GetAllOperationImpl<E, UUID, R> getAllOperation;

    private final GetByIdOperationImpl<E, UUID, R> getByIdOperation;

    private final UpdateOperationImpl<E, UUID, U, R> updateOperation;

    protected AbstractTransportationService(
            TransportationServiceRepository<E> repository,
            VehicleRepository vehicleRepository,
            EmployeeRepository employeeRepository,
            CurrentUserProvider currentUserProvider,
            EntityFactory<E,TransportationServiceCreationContext<C>> factory,
            Function<E, R> toResponse,
            BiConsumer<U, E> updateEntity
    ) {
        this.vehicleRepository = vehicleRepository;

        this.toResponse = toResponse;

        this.employeeRepository = employeeRepository;

        this.repository = repository;

        this.currentUserProvider = currentUserProvider;

        this.creator = new CreateOperationImpl<>(
                repository,
                factory::create,
                toResponse
        );

        this.deleteOperation = new DeleteOperationImpl<>(repository);

        this.getAllOperation = new GetAllOperationImpl<>(
                repository,
                toResponse
        );

        this.getByIdOperation = new GetByIdOperationImpl<>(
                repository,
                toResponse
        );

        this.updateOperation = new UpdateOperationImpl<>(
                repository,
                updateEntity,
                toResponse
        );

    }

    @Transactional
    public Result<R> create(C request) {

        Objects.requireNonNull(request);

        var companyId = currentUserProvider.getCompanyId();

        var vehicle = vehicleRepository.findByIdAndCompanyId(request.vehicleId(), companyId)
                .orElse(null);

        if (vehicle == null) {
            return Result.failure(
                    VehicleErrors.NOT_FOUND
            );
        }

        var employee = vehicle.getEmployee();

        if (employee == null) {
            return Result.failure(
                    VehicleErrors.VEHICLE_HAS_NO_ASSIGNED_EMPLOYEE
            );
        }

        var company = vehicle.getCompany();

        var context = new TransportationServiceCreationContext<>(
                request,
                company,
                vehicle,
                employee
        );

        return creator.create(context);
    }

    @Transactional
    public Result<R> update(UUID id, U request) {
        Objects.requireNonNull(request);

        return updateOperation.update(id, request);
    }

    @Transactional
    public Result<R> changeVehicle(UUID transportationServiceId,
                                   UUID vehicleId) {

        return withTransportationService(
                transportationServiceId,
                (transportationService, companyId) -> {

                    if (transportationService.getVehicle()
                            .getId().equals(vehicleId)) {
                        return Result.failure(
                                VehicleErrors.VEHICLE_ALREADY_ASSIGNED
                        );
                    }

                    var vehicle = vehicleRepository
                            .findByIdAndCompanyId(vehicleId, companyId)
                            .orElse(null);

                    if (vehicle == null) {
                        return Result.failure(VehicleErrors.NOT_FOUND);
                    }

                    if(vehicle.getEmployee() != null) {
                        return Result.failure(
                                VehicleErrors.VEHICLE_ALREADY_ASSIGNED
                        );
                    }

                    if (!repository.isVehicleQualifiedForTransportationService(
                            transportationServiceId, vehicleId)) {
                        return Result.failure(
                                VehicleErrors.VEHICLE_INSUFFICIENT_QUALIFICATIONS
                        );
                    }

                    transportationService.getVehicle().setEmployee(null);
                    vehicle.setEmployee(transportationService.getEmployee());
                    transportationService.setVehicle(vehicle);

                    return Result.success(
                            toResponse.apply(transportationService)
                    );
                }
        );
    }

    @Transactional
    public Result<R> changeEmployee(UUID transportationServiceId, UUID employeeId){

        return withTransportationService(
                transportationServiceId,
                (transportationService, companyId) -> {

                    var employee = employeeRepository.findByIdAndCompanyId(employeeId, companyId)
                            .orElse(null);

                    if (employee == null){
                        return Result.failure(
                                EmployeeErrors.NOT_FOUND
                        );
                    }

                    if (vehicleRepository.existsByEmployeeId(employeeId)) {
                        return Result.failure(
                                EmployeeErrors.EMPLOYEE_ALREADY_ASSIGNED
                                );
                    }

                    if (!repository.isEmployeeQualifiedForTransportationService(transportationServiceId, employeeId)) {
                        return Result.failure(
                                EmployeeErrors.EMPLOYEE_INSUFFICIENT_QUALIFICATIONS(
                                        "The employee does not meet the qualification "
                                        + "requirements of the transportation service."
                                )
                        );
                    }

                    transportationService.getVehicle().setEmployee(employee);
                    transportationService.setEmployee(employee);
                    return Result.success(toResponse.apply(transportationService));

                });


    }

    @Transactional
    public Result<Void> delete(UUID id) {
        return deleteOperation.delete(id);
    }

    public Result<List<R>> getAll() {
        return getAllOperation.getAll();
    }

    public Result<R> getById(UUID id) {
        return getByIdOperation.getById(id);
    }

    private Result<R> withTransportationService(
            UUID id,
            BiFunction<E, UUID, Result<R>> operation
    ) {
        var companyId = currentUserProvider.getCompanyId();

        var transportationService = repository
                .findByIdAndCompanyId(id, companyId)
                .orElse(null);

        if (transportationService == null) {
            return Result.failure(
                    TransportationServiceErrors.NOT_FOUND
            );
        }

        return operation.apply(transportationService, companyId);
    }
}
