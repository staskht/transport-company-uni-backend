package com.transport.transportcompany.common.mapper;

import com.transport.transportcompany.dto.client.ClientResponse;
import com.transport.transportcompany.dto.client.CreateClientRequest;
import com.transport.transportcompany.dto.client.UpdateClientRequest;
import com.transport.transportcompany.entity.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper extends GenericMapper<
        Client,
        ClientResponse,
        CreateClientRequest,
        UpdateClientRequest> {
}
