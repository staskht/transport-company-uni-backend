package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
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
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import com.transport.transportcompany.common.Error;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiConsumer;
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

    private final DeleteOperationImpl<E, UUID> deletor;

    private final GetAllOperationImpl<E, UUID, R> allGetter;

    private final GetByIdOperationImpl<E, UUID, R> getterById;

    private final UpdateOperationImpl<E, UUID, U, R> updater;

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

        this.deletor = new DeleteOperationImpl<>(repository);

        this.allGetter = new GetAllOperationImpl<>(
                repository,
                toResponse
        );

        this.getterById = new GetByIdOperationImpl<>(
                repository,
                toResponse
        );

        this.updater = new UpdateOperationImpl<>(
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
                    Error.notFound(
                            "VehicleNotFound",
                            "Vehicle was not found."
                    )
            );
        }

        var employee = vehicle.getEmployee();

        if (employee == null) {
            return Result.failure(
                    Error.conflict(
                            "VehicleHasNoAssignedEmployee",
                            "The vehicle has no assigned employee."
                    )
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

        return updater.update(id, request);
    }

    @Transactional
    public Result<R> changeVehicle(UUID transportationServiceId, UUID vehicleId){
        var companyId = currentUserProvider.getCompanyId();

        var transportationService = repository.findByIdAndCompanyId(transportationServiceId, companyId)
                .orElse(null);

        if (transportationService == null) {
            return Result.failure(
                    Error.notFound(
                            "TransportationServiceNotFound",
                            "TransportationService was not found."
                    )
            );
        }

        if (transportationService.getVehicle().getId().equals(vehicleId)) {
            return Result.failure(
                    Error.conflict(
                            "VehicleAlreadyAssigned",
                            "The vehicle has already been assigned."
                    )
            );
        }

        var vehicle = vehicleRepository.findByIdAndCompanyId(vehicleId, companyId)
                .orElse(null);

        if (vehicle == null) {
            return Result.failure(
                    Error.notFound(
                            "VehicleNotFound",
                            "Vehicle not found."
                    )
            );
        }

        if (!repository.isVehicleQualifiedForTransportationService(transportationServiceId, vehicleId)) {
            return Result.failure(
                    Error.conflict(
                            "VehicleInsufficientQualifications",
                            "The vehicle does not meet the qualification "
                                    + "requirements of the transportation service."
                    )
            );
        }

        transportationService.setVehicle(vehicle);
        return Result.success(toResponse.apply(transportationService));
    }

    @Transactional
    public Result<R> changeEmployee(UUID transportationServiceId, UUID employeeId){
        var companyId = currentUserProvider.getCompanyId();

        var transportationService = repository.findByIdAndCompanyId(transportationServiceId, companyId)
                .orElse(null);

        if (transportationService == null) {
            return Result.failure(
                    Error.notFound(
                            "TransportationServiceNotFound",
                            "TransportationService was not found."
                    )
            );
        }

        var employee = employeeRepository.findByIdAndCompanyId(employeeId, companyId)
                .orElse(null);

        if (employee == null){
            Result.failure(
                    Error.notFound(
                            "EmployeeNotFound",
                            "Employee was not found."
                    )
            );
        }

        if (vehicleRepository.existsByEmployeeId(employeeId)) {
            return Result.failure(
                    Error.conflict(
                            "EmployeeAlreadyAssigned",
                            "The employee is already assigned to a vehicle."
                    ));
        }

        if (repository.isEmployeeQualifiedForTransportationService(transportationServiceId, employeeId)) {
            return Result.failure(
                    Error.conflict(
                            "EmployeeInsufficientQualifications",
                            "The employee does not meet the qualification "
                                    + "requirements of the transportation service."
                    )
            );
        }

        transportationService.setEmployee(employee);
        return Result.success(toResponse.apply(transportationService));
    }

    @Transactional
    public Result<Void> delete(UUID id) {
        return deletor.delete(id);
    }

    public Result<List<R>> getAll() {
        return allGetter.getAll();
    }

    public Result<R> getById(UUID id) {
        return getterById.getById(id);
    }
}
