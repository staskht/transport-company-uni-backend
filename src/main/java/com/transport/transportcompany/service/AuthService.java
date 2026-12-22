package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.dto.auth.LoginRequest;
import com.transport.transportcompany.dto.auth.LoginResponse;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.UserRepository;
import com.transport.transportcompany.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public Result<LoginResponse> login(
            LoginRequest request
    ) {
        var user = userRepository
                .findByEmail(request.email())
                .orElse(null);

        if (user == null ||
                !passwordEncoder.matches(
                        request.password(),
                        user.getPasswordHash()
                )) {

            return Result.failure(
                    Error.unauthorized(
                            "InvalidCredentials",
                            "Invalid email or password."
                    )
            );
        }

        var company = companyRepository
                .findByOwner_Id(user.getId())
                .orElse(null);

        if (company == null) {
            return Result.failure(
                    Error.forbidden(
                            "CompanyAccessDenied",
                            "No company is associated with this user."
                    )
            );
        }

        var token = jwtService.generateToken(
                user.getId(),
                company.getId()
        );

        return Result.success(
                new LoginResponse(token)
        );
    }
}