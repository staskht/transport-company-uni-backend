package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.dto.passengerTransportation.CreatePassengerTransportationRequest;
import com.transport.transportcompany.dto.passengerTransportation.PassengerTransportationResponse;
import com.transport.transportcompany.dto.passengerTransportation.UpdatePassengerTransportationRequest;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface PassengerTransportationService extends
        CreateOperation<CreatePassengerTransportationRequest, PassengerTransportationResponse>,
        DeleteOperation<UUID>,
        GetAllOperation<PassengerTransportationResponse>,
        GetByIdOperation<PassengerTransportationResponse, UUID>,
        UpdateOperation<PassengerTransportationResponse, UUID, UpdatePassengerTransportationRequest> {
}
