package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.TransportationService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TransportationServiceRepository extends JpaRepository<TransportationService, UUID> {
}
