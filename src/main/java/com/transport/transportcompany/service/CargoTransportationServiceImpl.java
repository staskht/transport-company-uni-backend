package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.CargoTransportationMapper;
import com.transport.transportcompany.dto.cargoTransportation.*;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.CargoTransportation;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CargoTransportationRepository;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.CargoTransportationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CargoTransportationServiceImpl
        implements CargoTransportationService {

    private final CompanyRepository companyRepository;

    private final EmployeeRepository employeeRepository;

    private final VehicleRepository vehicleRepository;

    private final CreateOperationImpl<
            CargoTransportation,
            UUID,
            TransportationServiceCreationContext<
                    CreateCargoTransportationRequest>,
            CargoTransportationResponse
            > creator;

    private final DeleteOperationImpl<
            CargoTransportation, UUID
            > deletor;

    private final GetAllOperationImpl<
            CargoTransportation, UUID, CargoTransportationResponse
            > allGetter;

    private final GetByIdOperationImpl<
            CargoTransportation, UUID, CargoTransportationResponse
            > getterById;

    private final UpdateOperationImpl<
            CargoTransportation,
            UUID,
            UpdateCargoTransportationRequest,
            CargoTransportationResponse
            > updater;

    public CargoTransportationServiceImpl(
            CargoTransportationRepository repository,
            CompanyRepository companyRepository,
            EmployeeRepository employeeRepository,
            VehicleRepository vehicleRepository,
            EntityFactory<CargoTransportation,
                    TransportationServiceCreationContext<
                            CreateCargoTransportationRequest>> factory,
            CargoTransportationMapper mapper
    ) {

        this.companyRepository = companyRepository;
        this.employeeRepository = employeeRepository;
        this.vehicleRepository = vehicleRepository;

        this.creator = new CreateOperationImpl<>(
                repository,
                factory::create,
                mapper::toResponse
        );

        this.deletor = new DeleteOperationImpl<>(repository);

        this.allGetter = new GetAllOperationImpl<>(
                repository,
                mapper::toResponse
        );

        this.getterById = new GetByIdOperationImpl<>(
                repository,
                mapper::toResponse
        );

        this.updater = new UpdateOperationImpl<>(
                repository,
                mapper::update,
                mapper::toResponse
        );
    }

    @Override
    @Transactional
    public Result<CargoTransportationResponse> create(
            CreateCargoTransportationRequest request
    ) {
        if (request == null) {
            throw new IllegalArgumentException("request cannot be null");
        }

        if(!companyRepository.existsById(request.companyId()))
            return Result.failure(
                    Error.notFound(
                            "CompanyNotFound", "Company was not found."));

        if(!employeeRepository.existsById(request.employeeId()))
            return Result.failure(
                    Error.notFound(
                            "EmployeeNotFound", "Employee was not found."));

        if(!vehicleRepository.existsById(request.vehicleId()))
            return Result.failure(
                    Error.notFound(
                            "VehicleNotFound", "Vehicle was not found."));

        var company = companyRepository.getReferenceById(
                request.companyId()
        );

        var employee = employeeRepository.getReferenceById(
                request.employeeId()
        );

        var vehicle = vehicleRepository.getReferenceById(
                request.vehicleId()
        );

        var context = new TransportationServiceCreationContext<>(
                request, company, vehicle, employee);

        return creator.create(context);
    }

    @Override
    @Transactional
    public Result<CargoTransportationResponse> update(
            UUID id,
            UpdateCargoTransportationRequest request
    ) {
        if (request == null) {
            throw new IllegalArgumentException("request cannot be null");
        }
        return updater.update(id, request);
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID id) {
        return deletor.delete(id);
    }

    @Override
    public Result<List<CargoTransportationResponse>> getAll() {
        return allGetter.getAll();
    }

    @Override
    public Result<CargoTransportationResponse> getById(UUID id) {
        return getterById.getById(id);
    }
}