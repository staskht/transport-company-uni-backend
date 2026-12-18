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
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.repository.VehicleTypeRepository;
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
            VehicleRepository vehicleRepository,
            EntityFactory<Vehicle, VehicleCreationContext> vehicleFactory,
            VehicleMapper vehicleMapper
    ) {
        this.vehicleRepository = vehicleRepository;
        this.companyRepository = companyRepository;
        this.employeeRepository = employeeRepository;
        this.vehicleTypeRepository = vehicleTypeRepository;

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

        var employeeResult = employeeRepository.findById(createVehicleRequest.employeeId());

        if (employeeResult.isEmpty())
            return Result.failure(
                    Error.notFound(
                            "EmployeeNotFound",
                            "Employee was not found."
                    ));

        var employee = employeeResult.get();

        if (!employee.getCompany().getId().equals(createVehicleRequest.companyId())) {
            return Result.failure(
                    Error.validation(
                            "EmployeeAndVehicleCompanyMismatch",
                            "The vehicle and employee must belong to the same company."
                    ));
        }


        if (vehicleRepository.existsByEmployeeId(employee.getId())) {
            return Result.failure(
                    Error.validation(
                            "EmployeeAlreadyAssigned",
                            "The employee is already assigned to a vehicle."
                    ));
        }

        return creator.create(
                new VehicleCreationContext(createVehicleRequest,  company, employee ,vehicleType)
        );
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
