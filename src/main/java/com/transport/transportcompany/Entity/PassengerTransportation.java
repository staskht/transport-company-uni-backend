package com.transport.transportcompany.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "passenger_transportation")
@Getter
@Setter
@PrimaryKeyJoinColumn(name = "transportation_service_id")
public class PassengerTransportation extends TransportationService{

    @Positive
    @Column(name = "number_of_passengers", nullable = false)
    private int numberOfPassengers;
}
