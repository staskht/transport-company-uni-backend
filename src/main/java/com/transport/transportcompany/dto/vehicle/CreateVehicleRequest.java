package com.transport.transportcompany.dto.vehicle;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateVehicleRequest(
        UUID employeeId,

        @NotNull(message = "Company ID is required.")
        UUID companyId,

        @NotNull(message = "Vehicle type ID is required.")
        Long vehicleTypeId,

        @NotBlank(message = "Registration number cannot be blank.")
        @Size(max = 10, message = "Registration number cannot exceed 10 characters.")
        String registrationNumber
) {
}
