package com.transport.transportcompany.dto.qualification;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateQualificationRequest(
        @NotBlank(message = "Code cannot be blank.")
        @Size(max = 10, message = "Code has to stay withing 10 characters.")
        String code
) {
}
