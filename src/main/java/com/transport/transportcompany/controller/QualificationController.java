package com.transport.transportcompany.controller;


import com.transport.transportcompany.controller.common.AbstractCustomControllerBase;
import com.transport.transportcompany.dto.qualification.CreateQualificationRequest;
import com.transport.transportcompany.dto.qualification.UpdateQualificationRequest;
import com.transport.transportcompany.serviceContracts.QualificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/qualifications")
@RequiredArgsConstructor
public class QualificationController extends AbstractCustomControllerBase {

    private final QualificationService qualificationService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return returnResponse(
                qualificationService.getAll(),
                ResponseEntity::ok
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return returnResponse(
                qualificationService.getById(id),
                ResponseEntity::ok
        );
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody CreateQualificationRequest request) {

        return returnResponse(
                qualificationService.create(request),
                response -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateQualificationRequest request) {

        return returnResponse(
                qualificationService.update(id, request),
                ResponseEntity::ok
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return returnResponse(
                qualificationService.delete(id),
                () -> ResponseEntity.noContent().build()
        );
    }
}
