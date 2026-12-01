package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.function.BiConsumer;
import java.util.function.Function;
import com.transport.transportcompany.common.Error;

public class UpdateOperationImpl<Entity, ID, Update, Response> {

    private final JpaRepository<Entity, ID> repository;
    private final BiConsumer<Update, Entity> updateEntity;
    private final Function<Entity, Response> toResponse;

    public UpdateOperationImpl(
            JpaRepository<Entity, ID> repository,
            BiConsumer<Update, Entity> updateEntity,
            Function<Entity, Response> toResponse) {

        this.repository = repository;
        this.updateEntity = updateEntity;
        this.toResponse = toResponse;
    }

    public Result<Response> update(ID id, Update request) {
        var existing = repository.findById(id);

        if (existing.isEmpty()) {
            return Result.failure(
                    Error.notFound("Not found", "Entity not found"));
        }

        var entity = existing.get();

        updateEntity.accept(request, entity);

        return Result.success(toResponse.apply(entity));
    }
}