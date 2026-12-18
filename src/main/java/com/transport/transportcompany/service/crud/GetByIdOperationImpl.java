package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.serviceContracts.crud.GetByIdOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Objects;
import java.util.function.Function;

public class GetByIdOperationImpl <Entity, ID, Response>
        implements GetByIdOperation<Response, ID> {
    private final JpaRepository<Entity, ID> repository;
    private final Function<Entity, Response> toResponse;

    public GetByIdOperationImpl(
            JpaRepository<Entity, ID> repository,
            Function<Entity, Response> toResponse) {

        this.repository = Objects.requireNonNull(
                repository, "Repository is required.");


        this.toResponse = Objects.requireNonNull(
                toResponse, "Response mapping function is required.");
    }

    @Override
    public Result<Response> getById(ID id) {
        return repository.findById(id)
                .map(entity -> Result.success(toResponse.apply(entity)))
                .orElseGet(() -> Result.failure(
                        Error.notFound("Not found", "Entity not found")));
    }
}
