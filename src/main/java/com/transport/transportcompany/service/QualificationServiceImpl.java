package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.QualificationMapper;
import com.transport.transportcompany.dto.qualification.CreateQualificationRequest;
import com.transport.transportcompany.dto.qualification.QualificationResponse;
import com.transport.transportcompany.dto.qualification.UpdateQualificationRequest;
import com.transport.transportcompany.entity.Qualification;
import com.transport.transportcompany.repository.QualificationRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.QualificationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional(readOnly = true)
public class QualificationServiceImpl implements QualificationService {
    private final CreateOperationImpl<
            Qualification, Long, CreateQualificationRequest, QualificationResponse> createOperation;

    private final DeleteOperationImpl<Qualification, Long> deleteOperation;

    private final GetAllOperationImpl<Qualification, Long, QualificationResponse> getAllOperation;

    private final GetByIdOperationImpl<Qualification, Long, QualificationResponse> getByIdOperation;

    private final UpdateOperationImpl<
            Qualification, Long, UpdateQualificationRequest, QualificationResponse> updateOperation;

    public  QualificationServiceImpl(
            QualificationRepository qualificationRepository,
            QualificationMapper qualificationMapper)
    {

        this.createOperation = new CreateOperationImpl<>(
                qualificationRepository,
                qualificationMapper::toEntity,
                qualificationMapper::toResponse);

        this.deleteOperation = new DeleteOperationImpl<>(qualificationRepository);

        this.getAllOperation = new GetAllOperationImpl<>(
                qualificationRepository, qualificationMapper::toResponse);

        this.getByIdOperation = new GetByIdOperationImpl<>(
                qualificationRepository, qualificationMapper::toResponse);

        this.updateOperation = new UpdateOperationImpl<>(
                qualificationRepository,
                qualificationMapper::updateEntity,
                qualificationMapper::toResponse);
    }

    @Override
    @Transactional
    public Result<QualificationResponse> create(CreateQualificationRequest request) {
        Objects.requireNonNull(request);

        return createOperation.create(request);
    }

    @Override
    @Transactional
    public Result<Void> delete(Long id) {
        return deleteOperation.delete(id);
    }

    @Override
    public Result<List<QualificationResponse>> getAll() {
        return getAllOperation.getAll();
    }

    @Override
    public Result<QualificationResponse> getById(Long aLong) {
        return getByIdOperation.getById(aLong);
    }

    @Override
    @Transactional
    public Result<QualificationResponse> update(Long id, UpdateQualificationRequest request) {
        Objects.requireNonNull(request);

        return updateOperation.update(id,  request);
    }
}
