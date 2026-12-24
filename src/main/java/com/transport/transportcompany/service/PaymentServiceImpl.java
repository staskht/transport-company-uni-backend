package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.PaymentMapper;
import com.transport.transportcompany.dto.payment.CreatePaymentRequest;
import com.transport.transportcompany.dto.payment.PaymentCreationContext;
import com.transport.transportcompany.dto.payment.PaymentResponse;
import com.transport.transportcompany.entity.Payment;
import com.transport.transportcompany.entity.TransportationService;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.ClientRepository;
import com.transport.transportcompany.repository.GeneralTransportationServiceRepository;
import com.transport.transportcompany.repository.PaymentRepository;
import com.transport.transportcompany.repository.TransportationServiceRepository;
import com.transport.transportcompany.service.crud.CreateOperationImpl;
import com.transport.transportcompany.service.crud.GetAllOperationImpl;
import com.transport.transportcompany.service.crud.GetByIdOperationImpl;
import com.transport.transportcompany.serviceContracts.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class PaymentServiceImpl implements PaymentService {

    private final GeneralTransportationServiceRepository transportationServiceRepository;

    private final ClientRepository clientRepository;

    private final CreateOperationImpl<
            Payment,
            UUID,
            PaymentCreationContext,
            PaymentResponse
            > creator;

    private final GetAllOperationImpl<
            Payment, UUID, PaymentResponse
            > allGetter;

    private final GetByIdOperationImpl<
            Payment, UUID, PaymentResponse
            > getterById;

    public PaymentServiceImpl(
            PaymentRepository repository,
            GeneralTransportationServiceRepository transportationServiceRepository,
            ClientRepository clientRepository,
            EntityFactory<Payment,
                    PaymentCreationContext> factory,
            PaymentMapper mapper) {

        this.transportationServiceRepository = transportationServiceRepository;
        this.clientRepository = clientRepository;

        this.creator = new CreateOperationImpl<>(
                repository,
                factory::create,
                mapper::toResponse
        );

        this.allGetter = new GetAllOperationImpl<>(
                repository,
                mapper::toResponse
        );

        this.getterById = new GetByIdOperationImpl<>(
                repository,
                mapper::toResponse
        );
    }


    @Override
    @Transactional
    public Result<PaymentResponse> create(CreatePaymentRequest createPaymentRequest) {
        Objects.requireNonNull(createPaymentRequest);

        if(!transportationServiceRepository.existsById(createPaymentRequest.transportationServiceId())){
            return Result.failure(
                    Error.notFound(
                            "TransportationServiceNotFound",
                            "TransportationService was not found."));
        }

        if (!clientRepository.existsById(createPaymentRequest.clientId())){
            return Result.failure(
                    Error.notFound(
                            "ClientNotFound",
                            "Client was not found."));
        }

        var transportationService =
                transportationServiceRepository.getReferenceById(createPaymentRequest.transportationServiceId());

        var client = clientRepository.getReferenceById(createPaymentRequest.clientId());

        var context = new PaymentCreationContext(createPaymentRequest, transportationService, client);

        return creator.create(context);
    }

    @Override
    public Result<List<PaymentResponse>> getAll() {
        return  allGetter.getAll();
    }

    @Override
    public Result<PaymentResponse> getById(UUID uuid) {
        return getterById.getById(uuid);
    }
}
