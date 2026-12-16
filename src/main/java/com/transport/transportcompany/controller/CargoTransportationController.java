package com.transport.transportcompany.controller;

import com.transport.transportcompany.controller.common.AbstractCustomControllerBase;
import com.transport.transportcompany.dto.cargoTransportation.CreateCargoTransportationRequest;
import com.transport.transportcompany.dto.cargoTransportation.UpdateCargoTransportationRequest;
import com.transport.transportcompany.serviceContracts.CargoTransportationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cargo-transportations")
@RequiredArgsConstructor
public class CargoTransportationController
        extends AbstractCustomControllerBase {

    private final CargoTransportationService cargoTransportationService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return returnResponse(
                cargoTransportationService.getAll(),
                ResponseEntity::ok
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        return returnResponse(
                cargoTransportationService.getById(id),
                ResponseEntity::ok
        );
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateCargoTransportationRequest request) {

        return returnResponse(
                cargoTransportationService.create(request),
                response -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateCargoTransportationRequest request) {

        return returnResponse(
                cargoTransportationService.update(id, request),
                ResponseEntity::ok
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        return returnResponse(
                cargoTransportationService.delete(id),
                () -> ResponseEntity.noContent().build()
        );
    }
}