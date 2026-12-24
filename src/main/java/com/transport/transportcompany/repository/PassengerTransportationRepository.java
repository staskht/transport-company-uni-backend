package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.PassengerTransportation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PassengerTransportationRepository
        extends TransportationServiceRepository<PassengerTransportation>{
}
