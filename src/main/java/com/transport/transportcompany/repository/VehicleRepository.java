package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {
    boolean existsByEmployeeId(UUID employeeId);
    boolean existsByRegistrationNumber(String registrationNumber);
    Optional<Vehicle> findByIdAndCompanyId(UUID id, UUID companyId);
    boolean existsByRegistrationNumberAndIdNot(
            String registrationNumber,
            UUID id
    );
}

