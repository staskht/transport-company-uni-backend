package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.dto.company.CompanyResponse;
import com.transport.transportcompany.dto.company.CreateCompanyRequest;
import com.transport.transportcompany.dto.company.UpdateCompanyRequest;
import com.transport.transportcompany.dto.qualification.CreateQualificationRequest;
import com.transport.transportcompany.dto.qualification.QualificationResponse;
import com.transport.transportcompany.dto.qualification.UpdateQualificationRequest;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface QualificationService extends
        CreateOperation<CreateQualificationRequest, QualificationResponse>,
        DeleteOperation<Long>,
        GetAllOperation<QualificationResponse>,
        GetByIdOperation<QualificationResponse, Long>,
        UpdateOperation<QualificationResponse, Long, UpdateQualificationRequest> {
}
