package com.transport.transportcompany.dto.payment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record PaymentResponse(
        UUID id,
        UUID companyId,
        UUID transportationServiceId,
        UUID clientId,
        BigDecimal amount,
        LocalDate paymentDate
) {
}
