package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.serviceContracts.crud.CreateOperation;
import org.springframework.data.jpa.repository.JpaRepository;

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

        this.repository = repository;
        this.toEntity = toEntity;
        this.toResponse = toResponse;
    }

    @Override
    public Result<Response> create(Request request) {
        var entity = toEntity.apply(request);
        var savedEntity = repository.save(entity);

        return Result.success(toResponse.apply(savedEntity));
    }
}