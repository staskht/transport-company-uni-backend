package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.dto.vehicle.CreateVehicleRequest;
import com.transport.transportcompany.dto.vehicle.PatchVehicleRequest;
import com.transport.transportcompany.dto.vehicle.VehicleResponse;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface VehicleService extends
        CreateOperation<CreateVehicleRequest, VehicleResponse>,
        DeleteOperation<UUID>,
        GetAllOperation<VehicleResponse>,
        GetByIdOperation<VehicleResponse, UUID>{

    Result<VehicleResponse> patch(UUID id, PatchVehicleRequest patchVehicleRequest);
    Result<VehicleResponse> assignEmployee(UUID id, UUID employeeId);
    Result<VehicleResponse> unassignEmployee(UUID vehicleId);
    Result<VehicleResponse> transferCompany(UUID vehicleId, UUID companyId);
    Result<VehicleResponse> changeVehicleType(UUID vehicleId, long vehicleTypeId);
}
