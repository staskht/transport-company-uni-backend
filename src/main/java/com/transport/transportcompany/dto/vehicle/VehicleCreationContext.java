package com.transport.transportcompany.dto.vehicle;

import com.transport.transportcompany.entity.Company;
import com.transport.transportcompany.entity.Employee;
import com.transport.transportcompany.entity.VehicleType;
import jakarta.annotation.Nullable;

public record VehicleCreationContext(
        CreateVehicleRequest request,
        Company company,
        @Nullable Employee employee,
        VehicleType vehicleType) {

    public VehicleCreationContext(
            CreateVehicleRequest request,
            Company company,
            VehicleType vehicleType) {

        this(request, company, null, vehicleType);
    }
}
