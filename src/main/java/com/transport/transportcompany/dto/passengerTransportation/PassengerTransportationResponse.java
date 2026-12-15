package com.transport.transportcompany.dto.passengerTransportation;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record PassengerTransportationResponse(
        UUID id,
        UUID companyId,
        UUID vehicleId,
        UUID employeeId,

        @NotBlank
        @Size(max = 50)
        String startingPoint,

        @NotBlank
        @Size(max = 50)
        String endPoint,

        @NotNull
        LocalDate dateOfDeparture,

        LocalDate dateOfArrival,

        @NotNull
        @Positive
        @Digits(integer = 10, fraction = 2)
        BigDecimal expectedIncome,

        @Positive
        @NotNull
        int numberOfPassengers
) {
}
