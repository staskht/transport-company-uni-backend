package com.transport.transportcompany.controller.common;

import com.transport.transportcompany.common.Result;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.function.Function;
import java.util.function.Supplier;

public class AbstractCustomControllerBase {
    protected <T> ResponseEntity<?> returnResponse(
            Result<T> result,
            Function<T, ResponseEntity<?>> successResponse) {

        if (result.isFailure())
            return handleFailure(result);

        return successResponse.apply(result.getValue());
    }

    protected ResponseEntity<?> returnResponse(
            Result<Void> result,
            Supplier<ResponseEntity<?>> successResponse) {

        if (result.isFailure())
            return handleFailure(result);

        return successResponse.get();
    }

    private ResponseEntity<?> handleFailure(Result<?> result) {

        var error = result.getError();

        if (error == null)
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An unknown error occurred.");

        return switch (error.type()) {
            case VALIDATION -> ResponseEntity
                    .badRequest().body(error);

            case NOT_FOUND -> ResponseEntity
                    .status(HttpStatus.NOT_FOUND).body(error);

            case UNAUTHORIZED -> ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED).body(error);

            case CONFLICT -> ResponseEntity
                    .status(HttpStatus.CONFLICT).body(error);

            case FORBIDDEN -> ResponseEntity
                    .status(HttpStatus.FORBIDDEN).body(error);

            default -> throw new IllegalStateException(
                    "Unsupported error type: " + error.type());
        };
    }
}
