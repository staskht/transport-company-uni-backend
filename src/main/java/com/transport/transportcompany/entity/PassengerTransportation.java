package com.transport.transportcompany.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "passenger_transportation")
@NoArgsConstructor
@Getter
@Setter
@PrimaryKeyJoinColumn(name = "transportation_service_id")
public class PassengerTransportation extends TransportationService{

    @Positive
    @Column(name = "number_of_passengers", nullable = false)
    private int numberOfPassengers;
}
