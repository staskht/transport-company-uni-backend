package com.transport.transportcompany.factory;

import com.transport.transportcompany.dto.cargoTransportation.CreateCargoTransportationRequest;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.CargoTransportation;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import org.springframework.stereotype.Component;

@Component
public class CargoTransportationFactory extends
        AbstractTransportationServiceFactory<
                CargoTransportation,
                CreateCargoTransportationRequest> {

    @Override
    protected CargoTransportation instantiate() {
        return new CargoTransportation();
    }

    @Override
    protected void initializeSpecific(
            CargoTransportation entity,
            CreateCargoTransportationRequest request) {

        entity.setCargoDescription(request.cargoDescription());
        entity.setCargoWeight(request.cargoWeight());
    }
}
