package com.transport.transportcompany.service;

import com.transport.transportcompany.common.mapper.CargoTransportationMapper;
import com.transport.transportcompany.dto.cargoTransportation.*;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.CargoTransportation;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CargoTransportationRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.security.CurrentUserProvider;
import org.springframework.stereotype.Service;

@Service
public class CargoTransportationServiceImpl
        extends AbstractTransportationService<
        CargoTransportation,
        CreateCargoTransportationRequest,
        UpdateCargoTransportationRequest,
        CargoTransportationResponse> {

    public CargoTransportationServiceImpl(
            CargoTransportationRepository repository,
            VehicleRepository vehicleRepository,
            EmployeeRepository employeeRepository,
            CurrentUserProvider currentUserProvider,
            EntityFactory<
                    CargoTransportation,
                    TransportationServiceCreationContext<
                            CreateCargoTransportationRequest>> factory,
            CargoTransportationMapper mapper
    ) {
        super(
                repository,
                vehicleRepository,
                employeeRepository,
                currentUserProvider,
                factory,
                mapper::toResponse,
                mapper::update
        );
    }
}