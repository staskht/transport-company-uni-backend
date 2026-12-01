package com.transport.transportcompany.dto.company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCompanyRequest(
        @NotBlank(message = "Company name cannot be blank.")
        @Size(max = 50, message = "Company name has to stay withing 50 characters.")
        String companyName
) {
}
