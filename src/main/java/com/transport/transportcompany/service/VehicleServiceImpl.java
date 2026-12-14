package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.VehicleMapper;
import com.transport.transportcompany.dto.vehicle.CreateVehicleRequest;
import com.transport.transportcompany.dto.vehicle.PatchVehicleRequest;
import com.transport.transportcompany.dto.vehicle.VehicleResponse;
import com.transport.transportcompany.entity.Vehicle;
import com.transport.transportcompany.factory.VehicleFactory;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.repository.VehicleTypeRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.VehicleService;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

public class VehicleServiceImpl implements VehicleService {
    private final CompanyRepository companyRepository;

    private final EmployeeRepository employeeRepository;

    private final VehicleTypeRepository vehicleTypeRepository;

    private final VehicleFactory vehicleFactory;

    private final VehicleRepository vehicleRepository;

    private final VehicleMapper vehicleMapper;

    private final DeleteOperationImpl<Vehicle, UUID> deletor;

    private final GetAllOperationImpl<Vehicle, UUID, VehicleResponse> getall;

    private final GetByIdOperationImpl<Vehicle, UUID, VehicleResponse> getbyid;


    public VehicleServiceImpl(
            CompanyRepository companyRepository,
            EmployeeRepository employeeRepository,
            VehicleTypeRepository vehicleTypeRepository,
            VehicleRepository vehicleRepository,
            VehicleFactory vehicleFactory,
            VehicleMapper vehicleMapper
    ) {

        if (companyRepository == null) {
            throw new IllegalArgumentException("Company Repository is required.");
        }

        if (employeeRepository == null) {
            throw new IllegalArgumentException("Employee Repository is required.");
        }

        if (vehicleTypeRepository == null) {
            throw new IllegalArgumentException("Vehicle Type Repository is required.");
        }

        if (vehicleRepository == null) {
            throw new IllegalArgumentException("Vehicle Repository is required.");
        }

        if (vehicleFactory == null) {
            throw new IllegalArgumentException("Vehicle Factory is required.");
        }

        if (vehicleMapper == null) {
            throw new IllegalArgumentException("Vehicle Mapper is required.");
        }

        this.companyRepository = companyRepository;
        this.employeeRepository = employeeRepository;
        this.vehicleTypeRepository = vehicleTypeRepository;
        this.vehicleFactory = vehicleFactory;
        this.vehicleRepository = vehicleRepository;
        this.vehicleMapper = vehicleMapper;

        this.deletor = new DeleteOperationImpl<>(vehicleRepository);

        this.getall = new GetAllOperationImpl<>(vehicleRepository, vehicleMapper::toResponse);

        this.getbyid = new GetByIdOperationImpl<>(vehicleRepository, vehicleMapper::toResponse);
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

        if (!employeeRepository.existsById(createVehicleRequest.employeeId()))
            return Result.failure(
                    Error.notFound(
                            "EmployeeNotFound", "Employee was not found."));

        if (!vehicleTypeRepository.existsById(createVehicleRequest.vehicleTypeId()))
            return Result.failure(
                    Error.notFound(
                            "VehicleTypeNotFound", "Vehicle type was not found."));

        Vehicle vehicle =  vehicleFactory.create(createVehicleRequest);

        vehicleRepository.save(vehicle);

        return Result.success(vehicleMapper.toResponse(vehicle));
    }

    @Override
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
        var vehicleOptional = vehicleRepository.findById(id);

        if (vehicleOptional.isEmpty())
            return Result.failure(
                    Error.notFound("VehicleNotFound", "Vehicle not found."));

        Vehicle vehicle = vehicleOptional.get();

        if (patchVehicleRequest.vehicleTypeId() == null)
            return Result.failure(
                    Error.notFound("VehicleTypeNotFound", "Vehicle type not found."));

        vehicle.setVehicleType(vehicleTypeRepository.getReferenceById(
                patchVehicleRequest.vehicleTypeId()));

        vehicleMapper.patchEntity(patchVehicleRequest, vehicle);

        return Result.success(vehicleMapper.toResponse(vehicle));
    }
}
