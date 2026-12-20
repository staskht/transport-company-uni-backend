package com.transport.transportcompany.dto.payment;

import com.transport.transportcompany.entity.Client;
import com.transport.transportcompany.entity.TransportationService;

public record PaymentCreationContext(
        CreatePaymentRequest request,
        TransportationService transportationService,
        Client client) {
}
