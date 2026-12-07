package com.transport.transportcompany.dto.employee;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record UpdateEmployeeRequest(
        @NotNull(message = "Company ID cannot be null.")
        UUID companyId,

        @NotBlank(message = "First name cannot be blank.")
        @Size(max = 20, message = "First name cannot exceed 20 characters.")
        String firstName,

        @NotBlank(message = "Last name cannot be blank.")
        @Size(max = 20, message = "Last name cannot exceed 20 characters.")
        String lastName,

        @NotBlank(message = "Personal ID number cannot be blank.")
        @Size(max = 20, message = "Personal ID number cannot exceed 20 characters.")
        String personalIdentificationNumber,

        @NotNull(message = "Date of employment cannot be null.")
        LocalDate dateOfEmployment,

        @NotNull(message = "Salary cannot be null.")
        @Positive(message = "Salary must be positive.")
        @Digits(integer = 8, fraction = 2,
                message = "Salary cannot exceed 8 integer and 2 decimal digits.")
        BigDecimal salary
) {
}
