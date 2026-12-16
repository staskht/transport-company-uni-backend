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

@Service
@Transactional(readOnly = true)
public class QualificationServiceImpl implements QualificationService {
    private final CreateOperationImpl<
            Qualification, Long, CreateQualificationRequest, QualificationResponse> creator;

    private final DeleteOperationImpl<Qualification, Long> deletor;

    private final GetAllOperationImpl<Qualification, Long, QualificationResponse> allGetter;

    private final GetByIdOperationImpl<Qualification, Long, QualificationResponse> getterById;

    private final UpdateOperationImpl<
            Qualification, Long, UpdateQualificationRequest, QualificationResponse> updater;

    public  QualificationServiceImpl(
            QualificationRepository qualificationRepository,
            QualificationMapper qualificationMapper)
    {
        if (qualificationRepository == null) {
            throw new IllegalArgumentException("qualificationRepository cannot be null");
        }

        if (qualificationMapper == null) {
            throw new IllegalArgumentException("qualificationMapper cannot be null");
        }

        this.creator = new CreateOperationImpl<>(
                qualificationRepository,
                qualificationMapper::toEntity,
                qualificationMapper::toResponse);

        this.deletor = new DeleteOperationImpl<>(qualificationRepository);

        this.allGetter = new GetAllOperationImpl<>(
                qualificationRepository, qualificationMapper::toResponse);

        this.getterById = new GetByIdOperationImpl<>(
                qualificationRepository, qualificationMapper::toResponse);

        this.updater = new UpdateOperationImpl<>(
                qualificationRepository,
                qualificationMapper::updateEntity,
                qualificationMapper::toResponse);
    }

    @Override
    @Transactional
    public Result<QualificationResponse> create(CreateQualificationRequest createQualificationRequest) {
        if (createQualificationRequest == null) {
            throw new IllegalArgumentException("createQualificationRequest cannot be null");
        }
        return creator.create(createQualificationRequest);
    }

    @Override
    @Transactional
    public Result<Void> delete(Long id) {
        return deletor.delete(id);
    }

    @Override
    public Result<List<QualificationResponse>> getAll() {
        return allGetter.getAll();
    }

    @Override
    public Result<QualificationResponse> getById(Long aLong) {
        return getterById.getById(aLong);
    }

    @Override
    @Transactional
    public Result<QualificationResponse> update(Long id, UpdateQualificationRequest updateQualificationRequest) {
        if (updateQualificationRequest == null) {
            throw new IllegalArgumentException("updateQualificationRequest cannot be null");
        }

        return updater.update(id,  updateQualificationRequest);
    }
}
