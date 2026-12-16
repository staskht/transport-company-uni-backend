package com.transport.transportcompany.controller;

import com.transport.transportcompany.controller.common.AbstractCustomControllerBase;
import com.transport.transportcompany.dto.company.CreateCompanyRequest;
import com.transport.transportcompany.dto.company.UpdateCompanyRequest;
import com.transport.transportcompany.serviceContracts.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/companies")
@RequiredArgsConstructor
public class CompanyController extends AbstractCustomControllerBase {
    private final CompanyService companyService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return returnResponse(
                companyService.getAll(),
                ResponseEntity::ok
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        return returnResponse(
                companyService.getById(id),
                ResponseEntity::ok
        );
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateCompanyRequest request) {

        return returnResponse(
                companyService.create(request),
                response -> ResponseEntity
                        .created(URI.create(
                                "/api/v1/companies/" + response.id()))
                        .body(response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateCompanyRequest request) {

        return returnResponse(
                companyService.update(id, request),
                ResponseEntity::ok
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        return returnResponse(
                companyService.delete(id),
                () -> ResponseEntity.noContent().build()
        );
    }
}
