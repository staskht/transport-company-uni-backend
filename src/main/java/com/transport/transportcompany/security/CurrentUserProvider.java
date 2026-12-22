package com.transport.transportcompany.security;

import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CurrentUserProvider {

    private Jwt getJwt() {
        var authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (authentication == null ||
                !(authentication.getPrincipal() instanceof Jwt jwt)) {

            throw new AuthenticationCredentialsNotFoundException(
                    "Authenticated JWT was not found."
            );
        }

        return jwt;
    }

    public UUID getUserId() {
        return UUID.fromString(
                getJwt().getSubject()
        );
    }

    public UUID getCompanyId() {
        return UUID.fromString(
                getJwt().getClaimAsString("companyId")
        );
    }
}