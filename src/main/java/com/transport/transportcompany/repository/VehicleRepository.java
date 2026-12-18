package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {
    boolean existsByEmployeeId(UUID employeeId);
}
