package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.VehicleTypeMapper;
import com.transport.transportcompany.dto.vehicleType.CreateVehicleTypeRequest;
import com.transport.transportcompany.dto.vehicleType.UpdateVehicleTypeRequest;
import com.transport.transportcompany.dto.vehicleType.VehicleTypeResponse;
import com.transport.transportcompany.entity.VehicleType;
import com.transport.transportcompany.repository.VehicleTypeRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.VehicleTypeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional(readOnly = true)
public class VehicleTypeServiceImpl implements VehicleTypeService {

    private final CreateOperationImpl<
            VehicleType, Long, CreateVehicleTypeRequest, VehicleTypeResponse> createOperation;

    private final DeleteOperationImpl<VehicleType, Long> deleteOperation;

    private final GetAllOperationImpl<VehicleType, Long, VehicleTypeResponse> getAllOperation;

    private final GetByIdOperationImpl<VehicleType, Long, VehicleTypeResponse> getByIdOperation;

    private final UpdateOperationImpl<
            VehicleType, Long, UpdateVehicleTypeRequest, VehicleTypeResponse> updateOperation;

    public  VehicleTypeServiceImpl(
            VehicleTypeRepository vehicleTypeRepository, VehicleTypeMapper vehicleTypeMapper) {

        this.createOperation = new CreateOperationImpl<>(
                vehicleTypeRepository,
                vehicleTypeMapper::toEntity,
                vehicleTypeMapper::toResponse);

        this.deleteOperation = new DeleteOperationImpl<>(vehicleTypeRepository);

        this.getAllOperation = new GetAllOperationImpl<>(
                vehicleTypeRepository, vehicleTypeMapper::toResponse);

        this.getByIdOperation = new GetByIdOperationImpl<>(
                vehicleTypeRepository, vehicleTypeMapper::toResponse);

        this.updateOperation = new UpdateOperationImpl<>(
                vehicleTypeRepository,
                vehicleTypeMapper::updateEntity,
                vehicleTypeMapper::toResponse);
    }

    @Override
    @Transactional
    public Result<VehicleTypeResponse> create(CreateVehicleTypeRequest createVehicleTypeRequest) {
        Objects.requireNonNull(createVehicleTypeRequest);

        return createOperation.create(createVehicleTypeRequest);
    }

    @Override
    @Transactional
    public Result<Void> delete(Long id) {
        return deleteOperation.delete(id);
    }

    @Override
    public Result<List<VehicleTypeResponse>> getAll() {
        return getAllOperation.getAll();
    }

    @Override
    public Result<VehicleTypeResponse> getById(Long id) {
        return getByIdOperation.getById(id);
    }

    @Override
    @Transactional
    public Result<VehicleTypeResponse> update(
            Long id, UpdateVehicleTypeRequest updateVehicleTypeRequest) {

        Objects.requireNonNull(updateVehicleTypeRequest);

        return updateOperation.update(id, updateVehicleTypeRequest);
    }
}
