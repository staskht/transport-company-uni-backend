package com.transport.transportcompany.dto.transportationService;

import com.transport.transportcompany.entity.Company;
import com.transport.transportcompany.entity.Employee;
import com.transport.transportcompany.entity.Vehicle;

public record TransportationServiceCreationContext<Request extends CreateTransportationRequest>(
        Request request,
        Company company,
        Vehicle vehicle,
        Employee employee) {
}
