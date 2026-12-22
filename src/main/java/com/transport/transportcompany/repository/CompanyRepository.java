package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CompanyRepository extends JpaRepository<Company, UUID> {
    Optional<Company> findByOwner_Id(UUID ownerId);
}
