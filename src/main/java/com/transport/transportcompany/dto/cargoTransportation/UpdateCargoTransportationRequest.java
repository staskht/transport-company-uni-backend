package com.transport.transportcompany.dto.cargoTransportation;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdateCargoTransportationRequest(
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

        @NotBlank
        @Size(max = 100)
        String cargoDescription,

        @Positive
        @Digits(integer = 6, fraction = 3)
        @NotNull
        BigDecimal cargoWeight
) {
}
