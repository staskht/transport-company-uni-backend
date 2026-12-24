package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.dto.transportationService.CreateTransportationRequest;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface TransportationServiceOperations<
        C extends CreateTransportationRequest,
        U,
        R>
        extends CreateOperation<C, R>,
        UpdateOperation<R, UUID, U>,
        DeleteOperation<UUID>,
        GetAllOperation<R>,
        GetByIdOperation<R, UUID> {

    Result<R> changeVehicle(UUID transportationServiceId, UUID vehicleId);

    Result<R> changeEmployee(UUID transportationServiceId, UUID employeeId);
}