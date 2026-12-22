package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.CargoTransportationMapper;
import com.transport.transportcompany.dto.cargoTransportation.*;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.CargoTransportation;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CargoTransportationRepository;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.CargoTransportationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
import java.util.List;

@Service
public class CargoTransportationServiceImpl
        extends AbstractTransportationService<
        CargoTransportation,
        CreateCargoTransportationRequest,
        UpdateCargoTransportationRequest,
        CargoTransportationResponse>
        implements CargoTransportationService {

    public CargoTransportationServiceImpl(
            CargoTransportationRepository repository,
            VehicleRepository vehicleRepository,
            EntityFactory<
                    CargoTransportation,
                    TransportationServiceCreationContext<
                            CreateCargoTransportationRequest>> factory,
            CargoTransportationMapper mapper
    ) {
        super(
                repository,
                vehicleRepository,
                factory,
                mapper::toResponse,
                mapper::update
        );
    }
}