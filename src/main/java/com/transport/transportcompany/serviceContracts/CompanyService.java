package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.dto.company.CompanyResponse;
import com.transport.transportcompany.dto.company.CreateCompanyRequest;
import com.transport.transportcompany.dto.company.UpdateCompanyRequest;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface CompanyService extends
        CreateOperation<CreateCompanyRequest, CompanyResponse>,
        DeleteOperation<UUID>,
        GetAllOperation<CompanyResponse>,
        GetByIdOperation<CompanyResponse, UUID>,
        UpdateOperation<CompanyResponse, UUID, UpdateCompanyRequest> {
}
