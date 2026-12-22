package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.dto.transportationService.CreateTransportationRequest;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.TransportationService;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.service.crud.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import com.transport.transportcompany.common.Error;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;

@Transactional(readOnly = true)
public abstract class AbstractTransportationService<
        E extends TransportationService,
        C extends CreateTransportationRequest,
        U,
        R> {
    private final VehicleRepository vehicleRepository;

    private final CreateOperationImpl<
                E, UUID,
                TransportationServiceCreationContext<C>,
                R> creator;

    private final DeleteOperationImpl<E, UUID> deletor;

    private final GetAllOperationImpl<E, UUID, R> allGetter;

    private final GetByIdOperationImpl<E, UUID, R> getterById;

    private final UpdateOperationImpl<E, UUID, U, R> updater;

    protected AbstractTransportationService(
            JpaRepository<E, UUID> repository,
            VehicleRepository vehicleRepository,
            EntityFactory<E,TransportationServiceCreationContext<C>> factory,
            Function<E, R> toResponse,
            BiConsumer<U, E> updateEntity
    ) {
        this.vehicleRepository = vehicleRepository;

        this.creator = new CreateOperationImpl<>(
                repository,
                factory::create,
                toResponse
        );

        this.deletor = new DeleteOperationImpl<>(repository);

        this.allGetter = new GetAllOperationImpl<>(
                repository,
                toResponse
        );

        this.getterById = new GetByIdOperationImpl<>(
                repository,
                toResponse
        );

        this.updater = new UpdateOperationImpl<>(
                repository,
                updateEntity,
                toResponse
        );

    }

    @Transactional
    public Result<R> create(C request) {

        Objects.requireNonNull(request);

        var vehicle = vehicleRepository
                .findById(request.vehicleId())
                .orElse(null);

        if (vehicle == null) {
            return Result.failure(
                    Error.notFound(
                            "VehicleNotFound",
                            "Vehicle was not found."
                    )
            );
        }

        var employee = vehicle.getEmployee();

        if (employee == null) {
            return Result.failure(
                    Error.conflict(
                            "VehicleHasNoAssignedEmployee",
                            "The vehicle has no assigned employee."
                    )
            );
        }

        var company = vehicle.getCompany();

        var context = new TransportationServiceCreationContext<>(
                request,
                company,
                vehicle,
                employee
        );

        return creator.create(context);
    }

    @Transactional
    public Result<R> update(UUID id, U request) {
        Objects.requireNonNull(request);

        return updater.update(id, request);
    }

    @Transactional
    public Result<Void> delete(UUID id) {
        return deletor.delete(id);
    }

    public Result<List<R>> getAll() {
        return allGetter.getAll();
    }

    public Result<R> getById(UUID id) {
        return getterById.getById(id);
    }
}
