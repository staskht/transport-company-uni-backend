package com.transport.transportcompany.repository;

import com.transport.transportcompany.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeeRepository  extends JpaRepository<Employee, UUID> {
}
