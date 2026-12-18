package com.transport.transportcompany.dto.employee;

import com.transport.transportcompany.entity.Company;

public record EmployeeCreationContext(
        CreateEmployeeRequest request, Company company) {
}
