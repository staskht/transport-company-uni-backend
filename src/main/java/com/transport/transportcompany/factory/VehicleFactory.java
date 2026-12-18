package com.transport.transportcompany.factory;

import com.transport.transportcompany.common.mapper.VehicleMapper;
import com.transport.transportcompany.dto.vehicle.CreateVehicleRequest;
import com.transport.transportcompany.dto.vehicle.VehicleCreationContext;
import com.transport.transportcompany.entity.Vehicle;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VehicleFactory implements EntityFactory<Vehicle, VehicleCreationContext> {

    private final VehicleMapper vehicleMapper;

    @Override
    public Vehicle create(VehicleCreationContext context) {
        if (context == null) {
            throw new IllegalArgumentException("VehicleCreationContext is required.");
        }

        Vehicle vehicle = vehicleMapper.toEntity(context.request());

        vehicle.setCompany(context.company());

        vehicle.setVehicleType(context.vehicleType());

        if (context.employee() != null) {
            vehicle.setEmployee(context.employee());
        }

        return vehicle;
    }
}
