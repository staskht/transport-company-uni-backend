package com.transport.transportcompany.common.mapper;

import com.transport.transportcompany.dto.passengerTransportation.PassengerTransportationResponse;
import com.transport.transportcompany.dto.passengerTransportation.UpdatePassengerTransportationRequest;
import com.transport.transportcompany.entity.PassengerTransportation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PassengerTransportationMapper {

    @Mapping(target = "companyId", source = "company.id")
    @Mapping(target = "vehicleId", source = "vehicle.id")
    @Mapping(target = "employeeId", source = "employee.id")
    PassengerTransportationResponse toResponse(
            PassengerTransportation entity
    );

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "vehicle", ignore = true)
    @Mapping(target = "employee", ignore = true)
    void update(
            UpdatePassengerTransportationRequest request,
            @MappingTarget PassengerTransportation entity
    );
}