package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.ClientMapper;
import com.transport.transportcompany.dto.client.ClientResponse;
import com.transport.transportcompany.dto.client.CreateClientRequest;
import com.transport.transportcompany.dto.client.UpdateClientRequest;
import com.transport.transportcompany.entity.Client;
import com.transport.transportcompany.repository.ClientRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.ClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ClientServiceImpl implements ClientService {
    private final CreateOperationImpl<
            Client, UUID, CreateClientRequest, ClientResponse> createOperation;

    private final DeleteOperationImpl<Client, UUID> deleteOperation;

    private final GetAllOperationImpl<Client, UUID, ClientResponse> getAllOperation;

    private final GetByIdOperationImpl<Client, UUID, ClientResponse> getByIdOperation;

    private final UpdateOperationImpl<
            Client, UUID, UpdateClientRequest, ClientResponse> updateOperation;

    public ClientServiceImpl(ClientRepository repository, ClientMapper mapper) {

        this.createOperation = new CreateOperationImpl<>(
                repository, mapper::toEntity, mapper::toResponse);

        this.deleteOperation = new DeleteOperationImpl<>(repository);

        this.getAllOperation = new GetAllOperationImpl<>(repository, mapper::toResponse);

        this.getByIdOperation = new GetByIdOperationImpl<>(repository, mapper::toResponse);

        this.updateOperation = new UpdateOperationImpl<>(
                repository, mapper::updateEntity, mapper::toResponse);
    }
    @Override
    @Transactional
    public Result<ClientResponse> create(CreateClientRequest request) {
        Objects.requireNonNull(request);

        return createOperation.create(request);
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID uuid) {
        return deleteOperation.delete(uuid);
    }

    @Override
    public Result<List<ClientResponse>> getAll() {
        return getAllOperation.getAll();
    }

    @Override
    public Result<ClientResponse> getById(UUID uuid) {
        return getByIdOperation.getById(uuid);
    }

    @Override
    @Transactional
    public Result<ClientResponse> update(UUID uuid, UpdateClientRequest request) {
        Objects.requireNonNull(request);

        return updateOperation.update(uuid, request);
    }
}
