package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.serviceContracts.crud.CreateOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Objects;
import java.util.function.Function;

public class CreateOperationImpl<Entity, ID, Request, Response>
        implements CreateOperation<Request, Response> {

    private final JpaRepository<Entity, ID> repository;
    private final Function<Request, Entity> toEntity;
    private final Function<Entity, Response> toResponse;

    public CreateOperationImpl(
            JpaRepository<Entity, ID> repository,
            Function<Request, Entity> toEntity,
            Function<Entity, Response> toResponse) {

        this.repository = Objects.requireNonNull(
                repository, "Repository is required.");

        this.toEntity = Objects.requireNonNull(
                toEntity, "Entity creation function is required.");

        this.toResponse = Objects.requireNonNull(
                toResponse, "Response mapping function is required.");

    }

    @Override
    public Result<Response> create(Request request) {
        var entity = toEntity.apply(request);
        var savedEntity = repository.save(entity);

        return Result.success(toResponse.apply(savedEntity));
    }
}