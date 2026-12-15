package com.transport.transportcompany.dto.payment;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CreatePaymentRequest(

        @NotNull
        UUID transportationServiceId,

        @NotNull
        UUID clientId,

        @NotNull
        @Positive
        @Digits(integer = 8, fraction = 2)
        BigDecimal amount,

        @NotNull
        LocalDate paymentDate
) {
}
