package com.transport.transportcompany.factory;

import com.transport.transportcompany.dto.transportationService.CreateTransportationRequest;
import com.transport.transportcompany.entity.TransportationService;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class AbstractTransportationServiceFactory<
        Entity extends TransportationService,
        CRequest extends CreateTransportationRequest
        > implements EntityFactory<Entity, CRequest> {

    private final CompanyRepository companyRepository;
    private final VehicleRepository vehicleRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public final Entity create(CRequest request) {

        if (request == null) {
            throw new IllegalArgumentException("request cannot be null");
        }

        Entity entity = instantiate();

        initialize(entity, request);

        initializeSpecific(entity, request);

        return entity;
    }

    protected abstract Entity instantiate();

    protected abstract void initializeSpecific(
            Entity entity, CRequest request
    );

    private void initialize(Entity entity, CRequest request) {

        entity.setCompany(
                companyRepository.getReferenceById(
                        request.companyId()
                )
        );

        entity.setVehicle(
                vehicleRepository.getReferenceById(
                        request.vehicleId()
                )
        );

        entity.setEmployee(
                employeeRepository.getReferenceById(
                        request.employeeId()
                )
        );

        entity.setStartingPoint(request.startingPoint());
        entity.setEndPoint(request.endPoint());
        entity.setDateOfDeparture(request.dateOfDeparture());
        entity.setDateOfArrival(request.dateOfArrival());
        entity.setExpectedIncome(request.expectedIncome());
    }
}
