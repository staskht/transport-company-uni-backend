package com.transport.transportcompany.factory;

import com.transport.transportcompany.common.mapper.VehicleMapper;
import com.transport.transportcompany.dto.vehicle.CreateVehicleRequest;
import com.transport.transportcompany.entity.Vehicle;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VehicleFactory {

    private final VehicleMapper vehicleMapper;
    private final CompanyRepository companyRepository;
    private final EmployeeRepository employeeRepository;
    private final VehicleTypeRepository vehicleTypeRepository;

    public Vehicle create(CreateVehicleRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Create Vehicle Request is required.");
        }

        Vehicle vehicle = vehicleMapper.toEntity(request);

        vehicle.setCompany(
                companyRepository.getReferenceById(request.companyId())
        );

        vehicle.setVehicleType(
                vehicleTypeRepository.getReferenceById(request.vehicleTypeId())
        );

        if (request.employeeId() != null) {
            vehicle.setEmployee(
                    employeeRepository.getReferenceById(request.employeeId())
            );
        }

        return vehicle;
    }
}
