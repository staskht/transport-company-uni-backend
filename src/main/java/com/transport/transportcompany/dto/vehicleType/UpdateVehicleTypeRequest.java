package com.transport.transportcompany.dto.vehicleType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateVehicleTypeRequest(
        @NotBlank(message = "Type name cannot be blank.")
        @Size(max = 20, message = "Type name has to stay withing 20 characters.")
        String vehicleTypeName
) {
}
