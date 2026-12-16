package com.transport.transportcompany.controller;

import com.transport.transportcompany.controller.common.AbstractCustomControllerBase;
import com.transport.transportcompany.dto.passengerTransportation.CreatePassengerTransportationRequest;
import com.transport.transportcompany.dto.passengerTransportation.UpdatePassengerTransportationRequest;
import com.transport.transportcompany.serviceContracts.PassengerTransportationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/passenger-transportations")
@RequiredArgsConstructor
public class PassengerTransportationController
        extends AbstractCustomControllerBase {

    private final PassengerTransportationService passengerTransportationService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return returnResponse(
                passengerTransportationService.getAll(),
                ResponseEntity::ok
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        return returnResponse(
                passengerTransportationService.getById(id),
                ResponseEntity::ok
        );
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreatePassengerTransportationRequest request) {

        return returnResponse(
                passengerTransportationService.create(request),
                response -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdatePassengerTransportationRequest request) {

        return returnResponse(
                passengerTransportationService.update(id, request),
                ResponseEntity::ok
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        return returnResponse(
                passengerTransportationService.delete(id),
                () -> ResponseEntity.noContent().build()
        );
    }
}