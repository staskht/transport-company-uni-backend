package com.transport.transportcompany.factory;

import com.transport.transportcompany.common.mapper.PaymentMapper;
import com.transport.transportcompany.dto.payment.CreatePaymentRequest;
import com.transport.transportcompany.dto.payment.PaymentCreationContext;
import com.transport.transportcompany.entity.Payment;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.ClientRepository;
import com.transport.transportcompany.repository.TransportationServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentFactory
        implements EntityFactory<Payment, PaymentCreationContext> {

    private final PaymentMapper paymentMapper;

    @Override
    public Payment create(PaymentCreationContext context) {

        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }

        Payment payment = paymentMapper.toEntity(context.request());

        payment.setTransportationService(context.transportationService());

        payment.setClient(context.client());

        return payment;
    }
}
