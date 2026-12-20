package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.PassengerTransportationMapper;
import com.transport.transportcompany.dto.passengerTransportation.CreatePassengerTransportationRequest;
import com.transport.transportcompany.dto.passengerTransportation.PassengerTransportationResponse;
import com.transport.transportcompany.dto.passengerTransportation.UpdatePassengerTransportationRequest;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.PassengerTransportation;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.PassengerTransportationRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.PassengerTransportationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class PassengerTransportationServiceImpl
        implements PassengerTransportationService {

    private final CompanyRepository companyRepository;

    private final EmployeeRepository employeeRepository;

    private final VehicleRepository vehicleRepository;

    private final CreateOperationImpl<
                PassengerTransportation,
                UUID,
                TransportationServiceCreationContext<
                        CreatePassengerTransportationRequest>,
                PassengerTransportationResponse
                > creator;

    private final DeleteOperationImpl<
            PassengerTransportation, UUID
            > deletor;

    private final GetAllOperationImpl<
            PassengerTransportation, UUID, PassengerTransportationResponse
            > allGetter;

    private final GetByIdOperationImpl<
            PassengerTransportation, UUID, PassengerTransportationResponse
            > getterById;

    private final UpdateOperationImpl<
            PassengerTransportation,
            UUID,
            UpdatePassengerTransportationRequest,
            PassengerTransportationResponse
            > updater;

    public PassengerTransportationServiceImpl(
            PassengerTransportationRepository repository,
            CompanyRepository companyRepository,
            EmployeeRepository employeeRepository,
            VehicleRepository vehicleRepository,
            EntityFactory<PassengerTransportation,
                    TransportationServiceCreationContext<
                            CreatePassengerTransportationRequest>> factory,
            PassengerTransportationMapper mapper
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
    public Result<PassengerTransportationResponse> create(
            CreatePassengerTransportationRequest request
    ) {
        if (request == null) {
            throw new IllegalArgumentException("request cannot be null");
        }

        if(!companyRepository.existsById(request.companyId()))
            return Result.failure(
                    com.transport.transportcompany.common.Error.notFound(
                            "CompanyNotFound", "Company was not found."));

        if(!employeeRepository.existsById(request.employeeId()))
            return Result.failure(
                    com.transport.transportcompany.common.Error.notFound(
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
    public Result<PassengerTransportationResponse> update(
            UUID id,
            UpdatePassengerTransportationRequest request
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
    public Result<List<PassengerTransportationResponse>> getAll() {
        return allGetter.getAll();
    }

    @Override
    public Result<PassengerTransportationResponse> getById(UUID id) {
        return getterById.getById(id);
    }
}
