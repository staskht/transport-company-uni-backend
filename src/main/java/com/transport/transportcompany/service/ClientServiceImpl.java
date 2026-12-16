package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.ClientMapper;
import com.transport.transportcompany.dto.client.ClientResponse;
import com.transport.transportcompany.dto.client.CreateClientRequest;
import com.transport.transportcompany.dto.client.UpdateClientRequest;
import com.transport.transportcompany.dto.company.CompanyResponse;
import com.transport.transportcompany.dto.company.CreateCompanyRequest;
import com.transport.transportcompany.dto.company.UpdateCompanyRequest;
import com.transport.transportcompany.entity.Client;
import com.transport.transportcompany.entity.Company;
import com.transport.transportcompany.repository.ClientRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.ClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ClientServiceImpl implements ClientService {
    private final CreateOperationImpl<
            Client, UUID, CreateClientRequest, ClientResponse> creator;

    private final DeleteOperationImpl<Client, UUID> deleteor;

    private final GetAllOperationImpl<Client, UUID, ClientResponse> getall;

    private final GetByIdOperationImpl<Client, UUID, ClientResponse> getbyid;

    private final UpdateOperationImpl<
            Client, UUID, UpdateClientRequest, ClientResponse> updater;

    public ClientServiceImpl(ClientRepository repository, ClientMapper mapper) {

        if (repository == null) {
            throw new IllegalArgumentException("repository cannot be null");
        }

        if (mapper == null) {
            throw new IllegalArgumentException("mapper cannot be null");
        }

        this.creator = new CreateOperationImpl<>(
                repository, mapper::toEntity, mapper::toResponse);

        this.deleteor = new DeleteOperationImpl<>(repository);

        this.getall = new GetAllOperationImpl<>(repository, mapper::toResponse);

        this.getbyid = new GetByIdOperationImpl<>(repository, mapper::toResponse);

        this.updater = new UpdateOperationImpl<>(
                repository, mapper::updateEntity, mapper::toResponse);
    }
    @Override
    @Transactional
    public Result<ClientResponse> create(CreateClientRequest createClientRequest) {
        if (createClientRequest == null) {
            throw new IllegalArgumentException("createClientRequest cannot be null");
        }
        return creator.create(createClientRequest);
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID uuid) {
        return deleteor.delete(uuid);
    }

    @Override
    public Result<List<ClientResponse>> getAll() {
        return getall.getAll();
    }

    @Override
    public Result<ClientResponse> getById(UUID uuid) {
        return getbyid.getById(uuid);
    }

    @Override
    @Transactional
    public Result<ClientResponse> update(UUID uuid, UpdateClientRequest updateClientRequest) {
        if (updateClientRequest == null) {
            throw new IllegalArgumentException("updateClientRequest cannot be null");
        }
        return updater.update(uuid, updateClientRequest);
    }
}
