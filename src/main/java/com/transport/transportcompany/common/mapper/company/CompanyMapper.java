package com.transport.transportcompany.common.mapper.company;

import com.transport.transportcompany.common.mapper.GenericMapper;
import com.transport.transportcompany.dto.company.CompanyResponse;
import com.transport.transportcompany.dto.company.CreateCompanyRequest;
import com.transport.transportcompany.dto.company.UpdateCompanyRequest;
import com.transport.transportcompany.entity.Company;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapper extends GenericMapper<
        Company,
        CompanyResponse,
        CreateCompanyRequest,
        UpdateCompanyRequest> {
}
