package com.transport.transportcompany.common.mapper.company;

import com.transport.transportcompany.entity.Company;
import com.transport.transportcompany.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CompanyReferenceMapper {
    private final CompanyRepository companyRepository;

    @Named("toCompanyReference")
    public Company toCompanyReference(UUID companyId) {
        return companyRepository.getReferenceById(companyId);
    }
}
