package com.transport.transportcompany.common.mapper;

import com.transport.transportcompany.dto.payment.CreatePaymentRequest;
import com.transport.transportcompany.dto.payment.PaymentResponse;
import com.transport.transportcompany.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "transportationService", ignore = true)
    @Mapping(target = "client", ignore = true)
    Payment toEntity(CreatePaymentRequest request);

    @Mapping(source = "transportationService.id",
            target = "transportationServiceId")
    @Mapping(source = "transportationService.company.id",
            target = "companyId")
    @Mapping(source = "client.id", target = "clientId")
    PaymentResponse toResponse(Payment payment);
}