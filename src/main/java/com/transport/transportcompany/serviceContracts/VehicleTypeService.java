package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.dto.vehicleType.CreateVehicleTypeRequest;
import com.transport.transportcompany.dto.vehicleType.UpdateVehicleTypeRequest;
import com.transport.transportcompany.dto.vehicleType.VehicleTypeResponse;
import com.transport.transportcompany.serviceContracts.crud.*;

public interface VehicleTypeService extends
        CreateOperation<CreateVehicleTypeRequest, VehicleTypeResponse>,
        DeleteOperation<Long>,
        GetAllOperation<VehicleTypeResponse>,
        GetByIdOperation<VehicleTypeResponse, Long>,
        UpdateOperation<VehicleTypeResponse, Long, UpdateVehicleTypeRequest> {
}
