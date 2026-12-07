package com.transport.transportcompany.dto.employee;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record EmployeeResponse(
        UUID id,
        UUID companyId,
        String firstName,
        String lastName,
        String personalIdentificationNumber,
        LocalDate dateOfEmployment,
        BigDecimal salary
) {
}
