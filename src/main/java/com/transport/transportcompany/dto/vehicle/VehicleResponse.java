package com.transport.transportcompany.dto.vehicle;

import java.util.UUID;

public record VehicleResponse(
        UUID id,
        UUID employeeId,
        UUID companyId,
        long vehicleTypeId,
        String registrationNumber
) {
}
