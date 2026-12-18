package com.transport.transportcompany.service.crud;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.serviceContracts.crud.DeleteOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import com.transport.transportcompany.common.Error;

import java.util.Objects;

public class DeleteOperationImpl<Entity, ID> implements DeleteOperation<ID> {

    private final JpaRepository<Entity, ID> repository;

    public DeleteOperationImpl(
            JpaRepository<Entity, ID> repository) {

        this.repository = Objects.requireNonNull(
                repository, "Repository is required.");
    }

    @Override
    public Result<Void> delete(ID id) {
        var existing = repository.findById(id);

        if (existing.isEmpty()) {
            return Result.failure(
                    Error.notFound("Not found", "Entity not found"));
        }

        repository.delete(existing.get());

        return Result.success(null);
    }
}