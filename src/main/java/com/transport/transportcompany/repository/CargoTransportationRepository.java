package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.CargoTransportation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CargoTransportationRepository
        extends TransportationServiceRepository<CargoTransportation>{
}
