package com.transport.transportcompany.factory;

import com.transport.transportcompany.dto.passengerTransportation.CreatePassengerTransportationRequest;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.PassengerTransportation;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import org.springframework.stereotype.Component;

@Component
public class PassengerTransportationFactory extends
        AbstractTransportationServiceFactory<
                PassengerTransportation,
                CreatePassengerTransportationRequest
                > {

    @Override
    protected PassengerTransportation instantiate() {
        return new PassengerTransportation();
    }

    @Override
    protected void initializeSpecific(
            PassengerTransportation entity,
            CreatePassengerTransportationRequest request) {

        entity.setNumberOfPassengers(request.numberOfPassengers());
    }
}