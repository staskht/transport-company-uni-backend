package com.transport.transportcompany.controller;

import com.transport.transportcompany.controller.common.AbstractCustomControllerBase;
import com.transport.transportcompany.dto.vehicleType.CreateVehicleTypeRequest;
import com.transport.transportcompany.dto.vehicleType.UpdateVehicleTypeRequest;
import com.transport.transportcompany.serviceContracts.VehicleTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/vehicle-types")
@RequiredArgsConstructor
public class VehicleTypeController extends AbstractCustomControllerBase {

    private final VehicleTypeService vehicleTypeService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return returnResponse(
                vehicleTypeService.getAll(),
                ResponseEntity::ok
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return returnResponse(
                vehicleTypeService.getById(id),
                ResponseEntity::ok
        );
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateVehicleTypeRequest request) {

        return returnResponse(
                vehicleTypeService.create(request),
                response -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateVehicleTypeRequest request) {

        return returnResponse(
                vehicleTypeService.update(id, request),
                ResponseEntity::ok
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return returnResponse(
                vehicleTypeService.delete(id),
                () -> ResponseEntity.noContent().build()
        );
    }
}