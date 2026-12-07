package com.transport.transportcompany.common.mapper;

import com.transport.transportcompany.dto.vehicleType.CreateVehicleTypeRequest;
import com.transport.transportcompany.dto.vehicleType.UpdateVehicleTypeRequest;
import com.transport.transportcompany.dto.vehicleType.VehicleTypeResponse;
import com.transport.transportcompany.entity.VehicleType;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface VehicleTypeMapper extends GenericMapper<
        VehicleType,
        VehicleTypeResponse,
        CreateVehicleTypeRequest,
        UpdateVehicleTypeRequest> {
}
