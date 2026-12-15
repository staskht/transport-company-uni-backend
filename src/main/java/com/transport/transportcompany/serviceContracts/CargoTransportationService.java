package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.dto.cargoTransportation.CargoTransportationResponse;
import com.transport.transportcompany.dto.cargoTransportation.CreateCargoTransportationRequest;
import com.transport.transportcompany.dto.cargoTransportation.UpdateCargoTransportationRequest;
import com.transport.transportcompany.dto.client.ClientResponse;
import com.transport.transportcompany.dto.client.CreateClientRequest;
import com.transport.transportcompany.dto.client.UpdateClientRequest;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface CargoTransportationService extends
        CreateOperation<CreateCargoTransportationRequest, CargoTransportationResponse>,
        DeleteOperation<UUID>,
        GetAllOperation<CargoTransportationResponse>,
        GetByIdOperation<CargoTransportationResponse, UUID>,
        UpdateOperation<CargoTransportationResponse, UUID, UpdateCargoTransportationRequest> {
}
