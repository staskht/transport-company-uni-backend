package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.function.Function;

public class GetByIdOperationImpl <Entity, ID, Response>{
    private final JpaRepository<Entity, ID> repository;
    private final Function<Entity, Response> toResponse;

    public GetByIdOperationImpl(
            JpaRepository<Entity, ID> repository,
            Function<Entity, Response> toResponse) {

        this.repository = repository;
        this.toResponse = toResponse;
    }

    public Result<Response> getById(ID id) {
        return repository.findById(id)
                .map(entity -> Result.success(toResponse.apply(entity)))
                .orElseGet(() -> Result.failure(
                        Error.notFound("Not found", "Entity not found")));
    }
}
