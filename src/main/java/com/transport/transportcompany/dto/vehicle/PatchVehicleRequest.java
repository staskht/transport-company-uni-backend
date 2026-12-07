package com.transport.transportcompany.dto.vehicle;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PatchVehicleRequest(

        Long vehicleTypeId,

        @Size(max = 10, message = "Registration number cannot exceed 10 characters.")
        @Pattern(
                regexp = ".*\\S.*",
                message = "Registration number cannot be blank."
        )
        String registrationNumber
) {
}
