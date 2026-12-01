package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.function.Function;

public class CreateOperationImpl<Entity, ID, Create, Response> {

    private final JpaRepository<Entity, ID> repository;
    private final Function<Create, Entity> toEntity;
    private final Function<Entity, Response> toResponse;

    public CreateOperationImpl(
            JpaRepository<Entity, ID> repository,
            Function<Create, Entity> toEntity,
            Function<Entity, Response> toResponse) {

        this.repository = repository;
        this.toEntity = toEntity;
        this.toResponse = toResponse;
    }

    public Result<Response> create(Create request) {
        var entity = toEntity.apply(request);
        var savedEntity = repository.save(entity);

        return Result.success(toResponse.apply(savedEntity));
    }
}