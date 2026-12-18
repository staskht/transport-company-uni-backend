package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.serviceContracts.crud.GetAllOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public class GetAllOperationImpl<Entity, ID, Response>
        implements GetAllOperation<Response> {

    private final JpaRepository<Entity, ID> repository;
    private final Function<Entity, Response> toResponse;

    public GetAllOperationImpl(
            JpaRepository<Entity, ID> repository,
            Function<Entity, Response> toResponse) {

        this.repository = Objects.requireNonNull(
                repository, "Repository is required.");

        this.toResponse = Objects.requireNonNull(
                toResponse, "Response mapping function is required.");

    }

    @Override
    public Result<List<Response>> getAll() {
        var entities = repository.findAll()
                .stream()
                .map(toResponse)
                .toList();

        return Result.success(entities);
    }
}