package com.transport.transportcompany.dto.client;

import java.util.UUID;

public record ClientResponse(UUID id, String  firstName, String lastName) {
}
