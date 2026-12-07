package com.transport.transportcompany.dto.client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateClientRequest(
        @NotBlank(message = "First name cannot be blank.")
        @Size(max = 30, message = "First name has to stay withing 30 characters.")
        String  firstName,

        @NotBlank(message = "Last name cannot be blank.")
        @Size(max = 30, message = "Last name has to stay withing 30 characters.")
        String lastName
) {
}
