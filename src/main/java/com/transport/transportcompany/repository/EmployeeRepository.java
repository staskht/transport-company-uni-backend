package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.Employee;
import com.transport.transportcompany.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EmployeeRepository  extends JpaRepository<Employee, UUID> {
    Optional<Employee> findByIdAndCompanyId(UUID id, UUID companyId);
}
