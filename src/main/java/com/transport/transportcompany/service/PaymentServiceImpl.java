package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.PaymentMapper;
import com.transport.transportcompany.dto.payment.CreatePaymentRequest;
import com.transport.transportcompany.dto.payment.PaymentResponse;
import com.transport.transportcompany.entity.Payment;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.PaymentRepository;
import com.transport.transportcompany.service.crud.CreateOperationImpl;
import com.transport.transportcompany.service.crud.GetAllOperationImpl;
import com.transport.transportcompany.service.crud.GetByIdOperationImpl;
import com.transport.transportcompany.serviceContracts.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class PaymentServiceImpl implements PaymentService {
    private final CreateOperationImpl<
            Payment,
            UUID,
            CreatePaymentRequest,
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
            EntityFactory<Payment,
                    CreatePaymentRequest> factory,
            PaymentMapper mapper) {

        if(repository == null){
            throw new IllegalArgumentException("repository cannot be null");
        }

        if(factory == null){
            throw new IllegalArgumentException("factory cannot be null");
        }

        if(mapper == null){
            throw new IllegalArgumentException("mapper cannot be null");
        }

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
        if (createPaymentRequest == null){
            throw new IllegalArgumentException("createPaymentRequest cannot be null");
        }

        return creator.create(createPaymentRequest);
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
