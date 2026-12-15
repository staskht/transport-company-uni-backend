package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.PassengerTransportationMapper;
import com.transport.transportcompany.dto.passengerTransportation.CreatePassengerTransportationRequest;
import com.transport.transportcompany.dto.passengerTransportation.PassengerTransportationResponse;
import com.transport.transportcompany.dto.passengerTransportation.UpdatePassengerTransportationRequest;
import com.transport.transportcompany.entity.PassengerTransportation;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.PassengerTransportationRepository;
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

    private final CreateOperationImpl<
                PassengerTransportation,
                UUID,
                CreatePassengerTransportationRequest,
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
            EntityFactory<PassengerTransportation,
                    CreatePassengerTransportationRequest> factory,
            PassengerTransportationMapper mapper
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
    public Result<PassengerTransportationResponse> create(
            CreatePassengerTransportationRequest request
    ) {
        if (request == null) {
            throw new IllegalArgumentException("request cannot be null");
        }
        return creator.create(request);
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
