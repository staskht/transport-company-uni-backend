package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.PassengerTransportationMapper;
import com.transport.transportcompany.dto.passengerTransportation.CreatePassengerTransportationRequest;
import com.transport.transportcompany.dto.passengerTransportation.PassengerTransportationResponse;
import com.transport.transportcompany.dto.passengerTransportation.UpdatePassengerTransportationRequest;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.PassengerTransportation;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.PassengerTransportationRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.PassengerTransportationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class PassengerTransportationServiceImpl
        extends AbstractTransportationService<
        PassengerTransportation,
        CreatePassengerTransportationRequest,
        UpdatePassengerTransportationRequest,
        PassengerTransportationResponse>
        implements PassengerTransportationService {

    public PassengerTransportationServiceImpl(
            PassengerTransportationRepository repository,
            VehicleRepository vehicleRepository,
            EntityFactory<
                    PassengerTransportation,
                    TransportationServiceCreationContext<
                            CreatePassengerTransportationRequest>> factory,
            PassengerTransportationMapper mapper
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
