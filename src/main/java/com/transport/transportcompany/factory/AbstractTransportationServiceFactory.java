package com.transport.transportcompany.factory;

import com.transport.transportcompany.dto.transportationService.CreateTransportationRequest;
import com.transport.transportcompany.dto.transportationService.TransportationServiceCreationContext;
import com.transport.transportcompany.entity.TransportationService;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;

//@RequiredArgsConstructor
public abstract class AbstractTransportationServiceFactory<
        Entity extends TransportationService,
        Request extends CreateTransportationRequest
        > implements EntityFactory<Entity, TransportationServiceCreationContext<Request>> {

    @Override
    public final Entity create(TransportationServiceCreationContext<Request> context) {

        if (context == null) {
            throw new IllegalArgumentException("request cannot be null");
        }

        Entity entity = instantiate();

        initialize(entity, context);

        initializeSpecific(entity, context.request());

        return entity;
    }

    protected abstract Entity instantiate();

    protected abstract void initializeSpecific(
            Entity entity, Request request
    );

    private void initialize(Entity entity, TransportationServiceCreationContext<Request> context) {

        entity.setCompany(context.company());

        entity.setVehicle(context.vehicle());

        entity.setEmployee(context.employee());

        entity.setStartingPoint(context.request().startingPoint());
        entity.setEndPoint(context.request().endPoint());
        entity.setDateOfDeparture(context.request().dateOfDeparture());
        entity.setDateOfArrival(context.request().dateOfArrival());
        entity.setExpectedIncome(context.request().expectedIncome());
    }
}
