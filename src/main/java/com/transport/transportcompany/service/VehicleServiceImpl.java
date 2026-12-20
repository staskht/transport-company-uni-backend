package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.VehicleMapper;
import com.transport.transportcompany.dto.qualification.QualificationResponse;
import com.transport.transportcompany.dto.qualification.UpdateQualificationRequest;
import com.transport.transportcompany.dto.vehicle.CreateVehicleRequest;
import com.transport.transportcompany.dto.vehicle.PatchVehicleRequest;
import com.transport.transportcompany.dto.vehicle.VehicleCreationContext;
import com.transport.transportcompany.dto.vehicle.VehicleResponse;
import com.transport.transportcompany.dto.vehicleType.CreateVehicleTypeRequest;
import com.transport.transportcompany.dto.vehicleType.VehicleTypeResponse;
import com.transport.transportcompany.entity.Qualification;
import com.transport.transportcompany.entity.Vehicle;
import com.transport.transportcompany.entity.VehicleType;
import com.transport.transportcompany.factory.VehicleFactory;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.*;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.VehicleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class VehicleServiceImpl implements VehicleService {
    private final CompanyRepository companyRepository;

    private final VehicleRepository vehicleRepository;

    private final EmployeeRepository employeeRepository;

    private final VehicleTypeRepository vehicleTypeRepository;

    private final VehicleMapper vehicleMapper;

    private final QualificationRepository  qualificationRepository;

    private final CreateOperationImpl<
            Vehicle, UUID, VehicleCreationContext, VehicleResponse> creator;

    private final DeleteOperationImpl<Vehicle, UUID> deletor;

    private final GetAllOperationImpl<Vehicle, UUID, VehicleResponse> getall;

    private final GetByIdOperationImpl<Vehicle, UUID, VehicleResponse> getbyid;

    private final UpdateOperationImpl<
            Vehicle, UUID, PatchVehicleRequest, VehicleResponse> updater;


    public VehicleServiceImpl(
            CompanyRepository companyRepository,
            EmployeeRepository employeeRepository,
            VehicleTypeRepository vehicleTypeRepository,
            QualificationRepository qualificationRepository,
            VehicleRepository vehicleRepository,
            EntityFactory<Vehicle, VehicleCreationContext> vehicleFactory,
            VehicleMapper vehicleMapper
    ) {
        this.vehicleRepository = vehicleRepository;
        this.companyRepository = companyRepository;
        this.employeeRepository = employeeRepository;
        this.vehicleTypeRepository = vehicleTypeRepository;
        this.qualificationRepository = qualificationRepository;
        this.vehicleMapper = vehicleMapper;

        this.creator = new CreateOperationImpl<>(
                vehicleRepository,
                vehicleFactory::create,
                vehicleMapper::toResponse);

        this.deletor = new DeleteOperationImpl<>(vehicleRepository);

        this.getall = new GetAllOperationImpl<>(vehicleRepository, vehicleMapper::toResponse);

        this.getbyid = new GetByIdOperationImpl<>(vehicleRepository, vehicleMapper::toResponse);

        this.updater = new UpdateOperationImpl<>(
                vehicleRepository,
                vehicleMapper::patchEntity,
                vehicleMapper::toResponse);
    }

    @Override
    @Transactional
    public Result<VehicleResponse> create(CreateVehicleRequest createVehicleRequest) {

        if (createVehicleRequest == null) {
            throw new IllegalArgumentException("Create Vehicle Request is required.");
        }

        if (!companyRepository.existsById(createVehicleRequest.companyId()))
            return Result.failure(
                    Error.notFound(
                            "CompanyNotFound", "Company was not found."));

        if (!vehicleTypeRepository.existsById(createVehicleRequest.vehicleTypeId()))
            return Result.failure(
                    Error.notFound(
                            "VehicleTypeNotFound", "Vehicle type was not found."));

        var company = companyRepository.getReferenceById(
                createVehicleRequest.companyId()
        );

        var vehicleType = vehicleTypeRepository.getReferenceById(
                createVehicleRequest.vehicleTypeId());

        if (createVehicleRequest.employeeId() == null){
            return creator.create(
                    new VehicleCreationContext(createVehicleRequest,  company, vehicleType)
            );
        }

        var employee = employeeRepository.findById(createVehicleRequest.employeeId()).orElse(null);

        if (employee == null)
            return Result.failure(
                    Error.notFound(
                            "EmployeeNotFound",
                            "Employee was not found."
                    ));

        if (!employee.getCompany().getId().equals(createVehicleRequest.companyId())) {
            return Result.failure(
                    Error.conflict(
                            "EmployeeAndVehicleCompanyMismatch",
                            "The vehicle and employee must belong to the same company."
                    ));
        }


        if (vehicleRepository.existsByEmployeeId(employee.getId())) {
            return Result.failure(
                    Error.conflict(
                            "EmployeeAlreadyAssigned",
                            "The employee is already assigned to a vehicle."
                    ));
        }

        if (qualificationRepository.hasMissingQualifications(
                createVehicleRequest.vehicleTypeId(), employee.getId())){
            return Result.failure(
                    Error.conflict(
                            "InsufficientQualifications",
                            "The employee does not possess all the qualifications "
                                    + "required for this vehicle type."
                    ));
        }

        return creator.create(
                new VehicleCreationContext(createVehicleRequest,  company, employee ,vehicleType)
        );
    }

    @Override
    @Transactional
    public Result<VehicleResponse> assignEmployee(UUID id, UUID employeeId) {
        var vehicle = vehicleRepository.findById(id).orElse(null);

        if (vehicle == null){
            return Result.failure(
                    Error.notFound(
                            "VehicleNotFound",
                            "Vehicle was not found."
                    ));
        }

        var employee = employeeRepository.findById(employeeId).orElse(null);

        if (employee == null){
            return Result.failure(
                    Error.notFound(
                            "EmployeeNotFound",
                            "Employee was not found."
                    ));
            }

        if(!vehicle.getCompany().getId()
                .equals(employee.getCompany().getId())) {
            return Result.failure(
                    Error.conflict(
                            "EmployeeAndVehicleCompanyMismatch",
                            "The vehicle and employee must belong to the same company."
                    ));
        }

        if (vehicleRepository.existsByEmployeeId(employeeId)) {
            return Result.failure(
                    Error.conflict(
                            "EmployeeAlreadyAssigned",
                            "The employee is already assigned to a vehicle."
                    ));
        }

        if (qualificationRepository.hasMissingQualifications(
                vehicle.getVehicleType().getId(), employee.getId())){
            return Result.failure(
                    Error.conflict(
                            "InsufficientQualifications",
                            "The employee does not possess all the qualifications "
                                    + "required for this vehicle type."
                    ));
        }

        vehicle.setEmployee(employee);

        return Result.success(vehicleMapper.toResponse(vehicle));
        }


    @Override
    @Transactional
    public Result<VehicleResponse> unassignEmployee(UUID vehicleId){
        var vehicle = vehicleRepository.findById(vehicleId).orElse(null);

        if (vehicle == null){
            return Result.failure(
                    Error.notFound(
                            "VehicleNotFound",
                            "Vehicle was not found."
                    ));
        }

        if (vehicle.getEmployee() == null){
            return Result.failure(
                    Error.conflict(
                            "NoAssignedEmployeeToVehicle",
                            "Vehicle has no assigned employee."
                    ));
        }

        vehicle.setEmployee(null);
        return Result.success(vehicleMapper.toResponse(vehicle));
    }

    @Override
    @Transactional
    public Result<VehicleResponse> transferCompany(UUID vehicleId, UUID companyId){

        if (!companyRepository.existsById(companyId)){
            return Result.failure(
                    Error.notFound(
                            "CompanyNotFound",
                            "Company was not found."
                    ));
        }

        var vehicle = vehicleRepository.findById(vehicleId).orElse(null);

        if (vehicle == null){
            return Result.failure(
                    Error.notFound(
                            "VehicleNotFound",
                            "Vehicle was not found."
                    ));
        }

        if (vehicle.getCompany().getId().equals(companyId))
        {
            return Result.failure(
                    Error.conflict(
                            "VehicleAlreadyPartOfCompany",
                            "Vehicle is already part of the company."
                    ));
        }


        if (vehicleRepository.existsByEmployeeId(vehicle.getEmployee().getId())) {
            return Result.failure(
                    Error.conflict(
                            "AssignedEmployeeToVehicle",
                            "Vehicle cant be transferred to another company because an employee is assigned to it."
                    ));
        }

        var company = companyRepository.getReferenceById(companyId);

        vehicle.setCompany(company);

        return Result.success(vehicleMapper.toResponse(vehicle));
    }


    @Override
    @Transactional
    public Result<VehicleResponse> changeVehicleType(UUID vehicleId, long vehicleTypeId){

        if (!vehicleTypeRepository.existsById(vehicleTypeId)){
            return Result.failure(
                    Error.notFound(
                            "VehicleTypeNotFound",
                            "Vehicle type was not found."
                    ));
        }

        var vehicle = vehicleRepository.findById(vehicleId).orElse(null);

        if (vehicle == null){
            return Result.failure(
                    Error.notFound(
                            "VehicleNotFound",
                            "Vehicle was not found."
                    )
            );
        }

        if (vehicle.getVehicleType().getId() ==  vehicleTypeId){
            return Result.failure(
                    Error.conflict(
                            "VehicleAlreadyAssignedThatType",
                            "Vehicle is already that type."
                    )
            );
        }
        var vehicleType = vehicleTypeRepository.getReferenceById(vehicleTypeId);

        vehicle.setVehicleType(vehicleType);

        return Result.success(vehicleMapper.toResponse(vehicle));
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID id) {
        return deletor.delete(id);
    }

    @Override
    public Result<List<VehicleResponse>> getAll() {
        return this.getall.getAll();
    }

    @Override
    public Result<VehicleResponse> getById(UUID id) {
        return this.getbyid.getById(id);
    }


    @Transactional
    public Result<VehicleResponse> patch(UUID id, PatchVehicleRequest patchVehicleRequest) {
        if (patchVehicleRequest == null) {
            throw new IllegalArgumentException("Patch Vehicle Request is required.");
        }
        return updater.update(id, patchVehicleRequest);
    }

}
