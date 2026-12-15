package com.transport.transportcompany.factory;

import com.transport.transportcompany.common.mapper.PaymentMapper;
import com.transport.transportcompany.dto.payment.CreatePaymentRequest;
import com.transport.transportcompany.entity.Payment;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.ClientRepository;
import com.transport.transportcompany.repository.TransportationServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentFactory
        implements EntityFactory<Payment, CreatePaymentRequest> {

    private final PaymentMapper paymentMapper;
    private final TransportationServiceRepository transportationServiceRepository;
    private final ClientRepository clientRepository;

    @Override
    public Payment create(CreatePaymentRequest request) {

        var payment = paymentMapper.toEntity(request);

        payment.setTransportationService(transportationServiceRepository
                .getReferenceById(request.transportationServiceId()));

        payment.setClient(clientRepository
                .getReferenceById(request.clientId()));

        return payment;
    }
}
