package com.transport.transportcompany.common.mapper;

import com.transport.transportcompany.dto.cargoTransportation.CargoTransportationResponse;
import com.transport.transportcompany.dto.cargoTransportation.UpdateCargoTransportationRequest;
import com.transport.transportcompany.entity.CargoTransportation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CargoTransportationMapper {

    @Mapping(target = "companyId", source = "company.id")
    @Mapping(target = "vehicleId", source = "vehicle.id")
    @Mapping(target = "employeeId", source = "employee.id")
    CargoTransportationResponse toResponse(
            CargoTransportation entity
    );

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "vehicle", ignore = true)
    @Mapping(target = "employee", ignore = true)
    void update(
            UpdateCargoTransportationRequest request,
            @MappingTarget CargoTransportation entity
    );
}