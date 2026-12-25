package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.company.CompanyMapper;
import com.transport.transportcompany.dto.company.CompanyResponse;
import com.transport.transportcompany.dto.company.CreateCompanyRequest;
import com.transport.transportcompany.dto.company.UpdateCompanyRequest;
import com.transport.transportcompany.entity.Company;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.CompanyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional(readOnly = true)

public class CompanyServiceImpl implements CompanyService {

    private final CreateOperationImpl<
            Company, UUID, CreateCompanyRequest, CompanyResponse> createOperation;

    private final DeleteOperationImpl<Company, UUID> deleteOperation;

    private final GetAllOperationImpl<Company, UUID, CompanyResponse> getAllOperation;

    private final GetByIdOperationImpl<Company, UUID, CompanyResponse> getByIdOperation;

    private final UpdateOperationImpl<
            Company, UUID, UpdateCompanyRequest, CompanyResponse> updateOperation;

    public CompanyServiceImpl(CompanyRepository repository, CompanyMapper mapper) {

        this.createOperation = new CreateOperationImpl<>(
                repository, mapper::toEntity, mapper::toResponse);

        this.deleteOperation = new DeleteOperationImpl<>(repository);

        this.getAllOperation = new GetAllOperationImpl<>(repository, mapper::toResponse);

        this.getByIdOperation = new GetByIdOperationImpl<>(repository, mapper::toResponse);

        this.updateOperation = new UpdateOperationImpl<>(
                repository, mapper::updateEntity, mapper::toResponse);
    }

    @Override
    @Transactional
    public Result<CompanyResponse> create(CreateCompanyRequest request) {
        Objects.requireNonNull(request);

        return createOperation.create(request);
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID uuid) {
        return deleteOperation.delete(uuid);
    }

    @Override
    public Result<List<CompanyResponse>> getAll() {
        return getAllOperation.getAll();
    }

    @Override
    public Result<CompanyResponse> getById(UUID uuid) {
        return getByIdOperation.getById(uuid);
    }

    @Override
    @Transactional
    public Result<CompanyResponse> update(UUID uuid, UpdateCompanyRequest request) {
        Objects.requireNonNull(request);

        return updateOperation.update(uuid, request);
    }
}
