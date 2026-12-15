package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.CargoTransportationMapper;
import com.transport.transportcompany.dto.cargoTransportation.*;
import com.transport.transportcompany.entity.CargoTransportation;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CargoTransportationRepository;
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

    private final CreateOperationImpl<
            CargoTransportation,
            UUID,
            CreateCargoTransportationRequest,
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
            EntityFactory<CargoTransportation,
                    CreateCargoTransportationRequest> factory,
            CargoTransportationMapper mapper
    ) {

        if(repository == null) {
            throw new IllegalArgumentException("repository cannot be null");
        }

        if(mapper == null) {
            throw new IllegalArgumentException("mapper cannot be null");
        }

        if (factory == null) {
            throw new IllegalArgumentException("factory cannot be null");
        }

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
        return creator.create(request);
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