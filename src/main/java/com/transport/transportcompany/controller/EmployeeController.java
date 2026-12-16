package com.transport.transportcompany.controller;

import com.transport.transportcompany.controller.common.AbstractCustomControllerBase;
import com.transport.transportcompany.dto.employee.CreateEmployeeRequest;
import com.transport.transportcompany.dto.employee.UpdateEmployeeRequest;
import com.transport.transportcompany.serviceContracts.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController extends AbstractCustomControllerBase {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return returnResponse(
                employeeService.getAll(),
                ResponseEntity::ok
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        return returnResponse(
                employeeService.getById(id),
                ResponseEntity::ok
        );
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateEmployeeRequest request) {

        return returnResponse(
                employeeService.create(request),
                response -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEmployeeRequest request) {

        return returnResponse(
                employeeService.update(id, request),
                ResponseEntity::ok
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        return returnResponse(
                employeeService.delete(id),
                () -> ResponseEntity.noContent().build()
        );
    }
}