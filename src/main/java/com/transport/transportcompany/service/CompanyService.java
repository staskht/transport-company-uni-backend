package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.dto.CompanyResponseDto;
import com.transport.transportcompany.entity.Company;
import com.transport.transportcompany.repository.CompanyRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class CompanyService {
    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Async
    public CompletableFuture<Result<CompanyResponseDto>> getById(UUID id) {
        var company = companyRepository.findById(id);

        if (company.isEmpty()){
            return null;
        }
    }
}
