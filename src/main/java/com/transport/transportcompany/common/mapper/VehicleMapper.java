package com.transport.transportcompany.common.mapper;

import com.transport.transportcompany.dto.vehicle.CreateVehicleRequest;
import com.transport.transportcompany.dto.vehicle.PatchVehicleRequest;
import com.transport.transportcompany.dto.vehicle.VehicleResponse;
import com.transport.transportcompany.entity.Vehicle;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface VehicleMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "vehicleType", ignore = true)
    Vehicle toEntity(CreateVehicleRequest request);


    @Mapping(target = "employeeId", source = "employee.id")
    @Mapping(target = "companyId", source = "company.id")
    @Mapping(target = "vehicleTypeId", source = "vehicleType.id")
    VehicleResponse toResponse(Vehicle vehicle);


    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "vehicleType", ignore = true)
    void patchEntity(
            PatchVehicleRequest request,
            @MappingTarget Vehicle vehicle
    );
}
