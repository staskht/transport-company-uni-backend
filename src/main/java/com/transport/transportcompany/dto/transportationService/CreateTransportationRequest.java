package com.transport.transportcompany.dto.transportationService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public interface CreateTransportationRequest {
    UUID vehicleId();

    String startingPoint();
    String endPoint();

    LocalDate dateOfDeparture();
    LocalDate dateOfArrival();

    BigDecimal expectedIncome();
}
