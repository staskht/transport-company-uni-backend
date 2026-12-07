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
import java.util.UUID;

@Service
@Transactional(readOnly = true)

public class CompanyServiceImpl implements CompanyService {

    private final CreateOperationImpl<
            Company, UUID, CreateCompanyRequest, CompanyResponse> creator;

    private final DeleteOperationImpl<Company, UUID> deleteor;

    private final GetAllOperationImpl<Company, UUID, CompanyResponse> getall;

    private final GetByIdOperationImpl<Company, UUID, CompanyResponse> getbyid;

    private final UpdateOperationImpl<
            Company, UUID, UpdateCompanyRequest, CompanyResponse> updater;

    public CompanyServiceImpl(CompanyRepository repository, CompanyMapper mapper) {
        if (repository == null) {
            throw new IllegalArgumentException("repository cannot be null");
        }

        if (mapper == null) {
            throw new IllegalArgumentException("mapper cannot be null");
        }

        this.creator = new CreateOperationImpl<>(
                repository, mapper::toEntity, mapper::toResponse);

        this.deleteor = new DeleteOperationImpl<>(repository);

        this.getall = new GetAllOperationImpl<>(repository, mapper::toResponse);

        this.getbyid = new GetByIdOperationImpl<>(repository, mapper::toResponse);

        this.updater = new UpdateOperationImpl<>(
                repository, mapper::updateEntity, mapper::toResponse);
    }

    @Override
    @Transactional
    public Result<CompanyResponse> create(CreateCompanyRequest createCompanyRequest) {
        if (createCompanyRequest == null) {
            throw new IllegalArgumentException("createCompanyRequest cannot be null");
        }
        return creator.create(createCompanyRequest);
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID uuid) {
        return deleteor.delete(uuid);
    }

    @Override
    public Result<List<CompanyResponse>> getAll() {
        return getall.getAll();
    }

    @Override
    public Result<CompanyResponse> getById(UUID uuid) {
        return getbyid.getById(uuid);
    }

    @Override
    @Transactional
    public Result<CompanyResponse> update(UUID uuid, UpdateCompanyRequest updateCompanyRequest) {
        if (updateCompanyRequest == null) {
            throw new IllegalArgumentException("updateCompanyRequest cannot be null");
        }

        return updater.update(uuid, updateCompanyRequest);
    }
}
