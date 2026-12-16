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

@Service
@Transactional(readOnly = true)
public class VehicleTypeServiceImpl implements VehicleTypeService {

    private final CreateOperationImpl<
            VehicleType, Long, CreateVehicleTypeRequest, VehicleTypeResponse> creator;

    private final DeleteOperationImpl<VehicleType, Long> deletor;

    private final GetAllOperationImpl<VehicleType, Long, VehicleTypeResponse> allGetter;

    private final GetByIdOperationImpl<VehicleType, Long, VehicleTypeResponse> getterById;

    private final UpdateOperationImpl<
            VehicleType, Long, UpdateVehicleTypeRequest, VehicleTypeResponse> updater;

    public  VehicleTypeServiceImpl(
            VehicleTypeRepository vehicleTypeRepository, VehicleTypeMapper vehicleTypeMapper) {

        if  (vehicleTypeRepository == null) {
            throw new IllegalArgumentException("vehicleTypeRepository cannot be null");
        }

        if (vehicleTypeMapper == null) {
            throw new IllegalArgumentException("vehicleTypeMapper cannot be null");
        }

        this.creator = new CreateOperationImpl<>(
                vehicleTypeRepository,
                vehicleTypeMapper::toEntity,
                vehicleTypeMapper::toResponse);

        this.deletor = new DeleteOperationImpl<>(vehicleTypeRepository);

        this.allGetter = new GetAllOperationImpl<>(
                vehicleTypeRepository, vehicleTypeMapper::toResponse);

        this.getterById = new GetByIdOperationImpl<>(
                vehicleTypeRepository, vehicleTypeMapper::toResponse);

        this.updater = new UpdateOperationImpl<>(
                vehicleTypeRepository,
                vehicleTypeMapper::updateEntity,
                vehicleTypeMapper::toResponse);
    }

    @Override
    @Transactional
    public Result<VehicleTypeResponse> create(CreateVehicleTypeRequest createVehicleTypeRequest) {
        if (createVehicleTypeRequest == null) {
            throw new IllegalArgumentException("createVehicleTypeRequest cannot be null");
        }

        return creator.create(createVehicleTypeRequest);
    }

    @Override
    @Transactional
    public Result<Void> delete(Long id) {
        return deletor.delete(id);
    }

    @Override
    public Result<List<VehicleTypeResponse>> getAll() {
        return allGetter.getAll();
    }

    @Override
    public Result<VehicleTypeResponse> getById(Long id) {
        return getterById.getById(id);
    }

    @Override
    @Transactional
    public Result<VehicleTypeResponse> update(
            Long id, UpdateVehicleTypeRequest updateVehicleTypeRequest) {

        if  (updateVehicleTypeRequest == null) {
            throw new IllegalArgumentException("updateVehicleTypeRequest cannot be null");
        }
        return updater.update(id, updateVehicleTypeRequest);
    }
}
