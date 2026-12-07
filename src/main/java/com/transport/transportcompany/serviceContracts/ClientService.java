package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.dto.client.ClientResponse;
import com.transport.transportcompany.dto.client.CreateClientRequest;
import com.transport.transportcompany.dto.client.UpdateClientRequest;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface ClientService extends
        CreateOperation<CreateClientRequest, ClientResponse>,
        DeleteOperation<UUID>,
        GetAllOperation<ClientResponse>,
        GetByIdOperation<ClientResponse, UUID>,
        UpdateOperation<ClientResponse, UUID, UpdateClientRequest> {
}
