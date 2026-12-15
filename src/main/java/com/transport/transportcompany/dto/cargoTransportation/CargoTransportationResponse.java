package com.transport.transportcompany.dto.cargoTransportation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CargoTransportationResponse(

        UUID id,

        UUID companyId,
        UUID vehicleId,
        UUID employeeId,

        String startingPoint,
        String endPoint,

        LocalDate dateOfDeparture,
        LocalDate dateOfArrival,

        BigDecimal expectedIncome,

        String cargoDescription,

        BigDecimal cargoWeight

) {
}
