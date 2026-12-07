package com.transport.transportcompany.serviceContracts;

import com.transport.transportcompany.dto.company.CompanyResponse;
import com.transport.transportcompany.dto.employee.CreateEmployeeRequest;
import com.transport.transportcompany.dto.employee.EmployeeResponse;
import com.transport.transportcompany.dto.employee.UpdateEmployeeRequest;
import com.transport.transportcompany.serviceContracts.crud.*;

import java.util.UUID;

public interface EmployeeService extends
        CreateOperation<CreateEmployeeRequest, EmployeeResponse>,
        DeleteOperation<UUID> ,
        GetAllOperation<EmployeeResponse>,
        GetByIdOperation<EmployeeResponse, UUID>,
        UpdateOperation<EmployeeResponse, UUID, UpdateEmployeeRequest> {
}
