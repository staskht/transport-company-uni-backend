package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.dto.client.ClientResponse;
import com.transport.transportcompany.dto.client.CreateClientRequest;
import com.transport.transportcompany.dto.payment.CreatePaymentRequest;
import com.transport.transportcompany.dto.payment.PaymentResponse;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface PaymentService extends CreateOperation<CreatePaymentRequest, PaymentResponse>,
        GetAllOperation<PaymentResponse>,
        GetByIdOperation<PaymentResponse, UUID> {
}
