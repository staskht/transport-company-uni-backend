package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.error.EmployeeErrors;
import com.transport.transportcompany.common.error.VehicleErrors;
import com.transport.transportcompany.common.error.VehicleTypeErrors;
import com.transport.transportcompany.common.mapper.VehicleMapper;
import com.transport.transportcompany.dto.vehicle.CreateVehicleRequest;
import com.transport.transportcompany.dto.vehicle.PatchVehicleRequest;
import com.transport.transportcompany.dto.vehicle.VehicleCreationContext;
import com.transport.transportcompany.dto.vehicle.VehicleResponse;
import com.transport.transportcompany.entity.Employee;
import com.transport.transportcompany.entity.Vehicle;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.*;
import com.transport.transportcompany.security.CurrentUserProvider;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.VehicleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class VehicleServiceImpl implements VehicleService {
    private final CompanyRepository companyRepository;

    private final VehicleRepository vehicleRepository;

    private final EmployeeRepository employeeRepository;

    private final VehicleTypeRepository vehicleTypeRepository;

    private final CurrentUserProvider currentUserProvider;

    private final VehicleMapper vehicleMapper;

    private final QualificationRepository  qualificationRepository;

    private final CreateOperationImpl<
            Vehicle, UUID, VehicleCreationContext, VehicleResponse> createOperation;

    private final DeleteOperationImpl<Vehicle, UUID> deleteOperation;

    private final GetAllOperationImpl<Vehicle, UUID, VehicleResponse> getAllOperation;

    private final GetByIdOperationImpl<Vehicle, UUID, VehicleResponse> getByIdOperation;

    private final UpdateOperationImpl<
            Vehicle, UUID, PatchVehicleRequest, VehicleResponse> updateOperation;


    public VehicleServiceImpl(
            CompanyRepository companyRepository,
            EmployeeRepository employeeRepository,
            VehicleTypeRepository vehicleTypeRepository,
            QualificationRepository qualificationRepository,
            CurrentUserProvider currentUserProvider,
            VehicleRepository vehicleRepository,
            EntityFactory<Vehicle, VehicleCreationContext> vehicleFactory,
            VehicleMapper vehicleMapper
    ) {
        this.vehicleRepository = vehicleRepository;
        this.companyRepository = companyRepository;
        this.employeeRepository = employeeRepository;
        this.vehicleTypeRepository = vehicleTypeRepository;
        this.qualificationRepository = qualificationRepository;
        this.currentUserProvider = currentUserProvider;
        this.vehicleMapper = vehicleMapper;

        this.createOperation = new CreateOperationImpl<>(
                vehicleRepository,
                vehicleFactory::create,
                vehicleMapper::toResponse);

        this.deleteOperation = new DeleteOperationImpl<>(vehicleRepository);

        this.getAllOperation = new GetAllOperationImpl<>(vehicleRepository, vehicleMapper::toResponse);

        this.getByIdOperation = new GetByIdOperationImpl<>(vehicleRepository, vehicleMapper::toResponse);

        this.updateOperation = new UpdateOperationImpl<>(
                vehicleRepository,
                vehicleMapper::patchEntity,
                vehicleMapper::toResponse);
    }

    @Override
    @Transactional
    public Result<VehicleResponse> create(CreateVehicleRequest request) {

        Objects.requireNonNull(request);

        var vehicleType = vehicleTypeRepository.findById(request.vehicleTypeId())
                .orElse(null);

        if (vehicleType == null) {
            return Result.failure(
                    VehicleTypeErrors.NOT_FOUND);
        }


        if (vehicleRepository.existsByRegistrationNumber(request.registrationNumber())){
            return Result.failure(
                    VehicleErrors.REGISTRATION_NUMBER_EXISTS
            );
        }


        var companyId = currentUserProvider.getCompanyId();

        var company = companyRepository.getReferenceById(
                companyId
        );

        if (request.employeeId() == null){
            return createOperation.create(
                    new VehicleCreationContext(request,  company, vehicleType)
            );
        }

        var employeeResult = validateEmployeeAssignment(
                request.employeeId(), companyId, request.vehicleTypeId());

        if (employeeResult.isFailure()) {
            return Result.failure(employeeResult.getError());
        }

        return createOperation.create(
                new VehicleCreationContext(request,  company, employeeResult.getValue() ,vehicleType)
        );
    }

    @Override
    @Transactional
    public Result<VehicleResponse> assignEmployee(UUID vehicleId, UUID employeeId) {

        var companyId = currentUserProvider.getCompanyId();

        var vehicle = vehicleRepository.findByIdAndCompanyId(vehicleId, companyId)
                .orElse(null);

        if (vehicle == null){
            return Result.failure(
                    VehicleErrors.NOT_FOUND);
        }

        var employeeResult = validateEmployeeAssignment(
                employeeId, companyId, vehicle.getVehicleType().getId());

        if (employeeResult.isFailure()){
            return Result.failure(employeeResult.getError());
        }
        vehicle.setEmployee(employeeResult.getValue());

        return Result.success(vehicleMapper.toResponse(vehicle));
        }


    @Override
    @Transactional
    public Result<VehicleResponse> unassignEmployee(UUID vehicleId){

        var companyId = currentUserProvider.getCompanyId();

        var vehicle = vehicleRepository.findByIdAndCompanyId(vehicleId, companyId)
                .orElse(null);

        if (vehicle == null){
            return Result.failure(
                    VehicleErrors.NOT_FOUND
            );
        }

        if (vehicle.getEmployee() == null){
            return Result.failure(
                    VehicleErrors.VEHICLE_HAS_NO_ASSIGNED_EMPLOYEE
            );
        }

        vehicle.setEmployee(null);
        return Result.success(vehicleMapper.toResponse(vehicle));
    }

    @Override
    @Transactional
    public Result<VehicleResponse> changeVehicleType(UUID vehicleId, long vehicleTypeId){

        var vehicleType = vehicleTypeRepository.findById(vehicleTypeId).orElse(null);

        if (vehicleType == null){
            return Result.failure(
                    VehicleTypeErrors.NOT_FOUND
            );
        }
        var companyId = currentUserProvider.getCompanyId();

        var vehicle = vehicleRepository.findByIdAndCompanyId(vehicleId, companyId)
                .orElse(null);

        if (vehicle == null){
            return Result.failure(
                    VehicleErrors.NOT_FOUND
            );
        }

        if (vehicle.getVehicleType().getId() ==  vehicleTypeId){
            return Result.failure(
                    VehicleErrors.VEHICLE_ASSIGNED_VEHICLE_TYPE
            );
        }

        vehicle.setVehicleType(vehicleType);
        vehicle.setEmployee(null);

        return Result.success(vehicleMapper.toResponse(vehicle));
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID vehicleId) {
        return deleteOperation.delete(vehicleId);
    }

    @Override
    public Result<List<VehicleResponse>> getAll() {
        return this.getAllOperation.getAll();
    }

    @Override
    public Result<VehicleResponse> getById(UUID vehicleId) {
        return this.getByIdOperation.getById(vehicleId);
    }


    @Override
    @Transactional
    public Result<VehicleResponse> patch(UUID vehicleId, PatchVehicleRequest request) {
        Objects.requireNonNull(request);


        if (request.registrationNumber() != null &&
                vehicleRepository.existsByRegistrationNumberAndIdNot(request.registrationNumber(), vehicleId)){
            return Result.failure(
                    VehicleErrors.REGISTRATION_NUMBER_EXISTS
            );
        }



        return updateOperation.update(vehicleId, request);
    }

    private Result<Employee> validateEmployeeAssignment(
            UUID employeeId,
            UUID companyId,
            long vehicleTypeId
    ) {
        var employee = employeeRepository
                .findByIdAndCompanyId(employeeId, companyId)
                .orElse(null);

        if (employee == null) {
            return Result.failure(
                    EmployeeErrors.NOT_FOUND
            );
        }

        if (vehicleRepository.existsByEmployeeId(employeeId)) {
            return Result.failure(
                    EmployeeErrors.EMPLOYEE_ALREADY_ASSIGNED
            );
        }

        if (qualificationRepository.hasMissingQualifications(
                vehicleTypeId, employeeId)) {
            return Result.failure(
                    EmployeeErrors.EMPLOYEE_INSUFFICIENT_QUALIFICATIONS(
                            "The employee does not possess all the qualifications "
                            + "required for this vehicle type.")
                    );
        }

        return Result.success(employee);
    }


}
