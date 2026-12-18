package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.serviceContracts.crud.UpdateOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import com.transport.transportcompany.common.Error;

public class UpdateOperationImpl<Entity, ID, Request, Response>
        implements UpdateOperation<Response, ID, Request> {

    private final JpaRepository<Entity, ID> repository;
    private final BiConsumer<Request, Entity> updateEntity;
    private final Function<Entity, Response> toResponse;

    public UpdateOperationImpl(
            JpaRepository<Entity, ID> repository,
            BiConsumer<Request, Entity> updateEntity,
            Function<Entity, Response> toResponse) {

        this.repository = Objects.requireNonNull(
                repository, "Repository is required.");

        this.updateEntity = Objects.requireNonNull(
                updateEntity, "Entity updating function is required.");

        this.toResponse = Objects.requireNonNull(
                toResponse, "Response mapping function is required.");

    }

    @Override
    public Result<Response> update(ID id, Request request) {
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