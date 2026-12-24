package com.transport.transportcompany.service;

import com.transport.transportcompany.common.mapper.PassengerTransportationMapper;
import com.transport.transportcompany.dto.passengerTransportation.CreatePassengerTransportationRequest;
import com.transport.transportcompany.dto.passengerTransportation.PassengerTransportationResponse;
import com.transport.transportcompany.dto.passengerTransportation.UpdatePassengerTransportationRequest;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.PassengerTransportation;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.PassengerTransportationRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.security.CurrentUserProvider;
import org.springframework.stereotype.Service;

@Service
public class PassengerTransportationServiceImpl
        extends AbstractTransportationService<
        PassengerTransportation,
        CreatePassengerTransportationRequest,
        UpdatePassengerTransportationRequest,
        PassengerTransportationResponse> {

    public PassengerTransportationServiceImpl(
            PassengerTransportationRepository repository,
            VehicleRepository vehicleRepository,
            EmployeeRepository employeeRepository,
            CurrentUserProvider currentUserProvider,
            EntityFactory<
                    PassengerTransportation,
                    TransportationServiceCreationContext<
                            CreatePassengerTransportationRequest>> factory,
            PassengerTransportationMapper mapper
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
