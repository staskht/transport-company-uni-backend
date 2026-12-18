package com.transport.transportcompany.factory;

import com.transport.transportcompany.common.mapper.EmployeeMapper;
import com.transport.transportcompany.dto.employee.CreateEmployeeRequest;
import com.transport.transportcompany.dto.employee.EmployeeCreationContext;
import com.transport.transportcompany.entity.Employee;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmployeeFactory
        implements EntityFactory<Employee, EmployeeCreationContext> {

    private final EmployeeMapper employeeMapper;

    @Override
    public Employee create(EmployeeCreationContext context) {
        if  (context == null) {
            throw new NullPointerException("context is null");
        }

        Employee employee = employeeMapper.toEntity(context.request());

        employee.setCompany(context.company());

        return employee;
    }
}
