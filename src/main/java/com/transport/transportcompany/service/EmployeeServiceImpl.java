package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Result;
import com.transport.transportcompany.common.mapper.EmployeeMapper;
import com.transport.transportcompany.dto.employee.CreateEmployeeRequest;
import com.transport.transportcompany.dto.employee.EmployeeCreationContext;
import com.transport.transportcompany.dto.employee.EmployeeResponse;
import com.transport.transportcompany.dto.employee.UpdateEmployeeRequest;
import com.transport.transportcompany.entity.Employee;
import com.transport.transportcompany.factory.interfaces.EntityFactory;
import com.transport.transportcompany.repository.CompanyRepository;
import com.transport.transportcompany.repository.EmployeeRepository;
import com.transport.transportcompany.security.CurrentUserProvider;
import com.transport.transportcompany.service.crud.*;
import com.transport.transportcompany.serviceContracts.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final CompanyRepository companyRepository;

    private final CurrentUserProvider  currentUserProvider;

    private final CreateOperationImpl<
            Employee, UUID, EmployeeCreationContext, EmployeeResponse> createOperation;

    private final DeleteOperationImpl<Employee, UUID> deleteOperation;

    private final GetAllOperationImpl<Employee, UUID, EmployeeResponse> getAllOperation;

    private final GetByIdOperationImpl<Employee, UUID, EmployeeResponse> getByIdOperation;

    private final UpdateOperationImpl<
            Employee, UUID, UpdateEmployeeRequest, EmployeeResponse> updateOperation;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            EmployeeMapper mapper,
            CompanyRepository companyRepository,
            CurrentUserProvider currentUserProvider,
            EntityFactory<Employee,
                    EmployeeCreationContext> factory) {

        this.companyRepository = companyRepository;

        this.currentUserProvider = currentUserProvider;

        this.createOperation = new CreateOperationImpl<>(
                employeeRepository, factory::create, mapper::toResponse);

        this.deleteOperation = new DeleteOperationImpl<>(employeeRepository);

        this.getAllOperation = new GetAllOperationImpl<>(employeeRepository, mapper::toResponse);

        this.getByIdOperation = new GetByIdOperationImpl<>(employeeRepository, mapper::toResponse);

        this.updateOperation = new UpdateOperationImpl<>(
                employeeRepository, mapper::updateEntity, mapper::toResponse);
    }
    @Override
    @Transactional
    public Result<EmployeeResponse> create(CreateEmployeeRequest request) {
        Objects.requireNonNull(request);

        var companyId = currentUserProvider.getCompanyId();

        var company = companyRepository.getReferenceById(companyId);

        var context = new EmployeeCreationContext(request, company);

        return createOperation.create(context);
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID uuid) {
        return this.deleteOperation.delete(uuid);
    }

    @Override
    public Result<List<EmployeeResponse>> getAll() {
        return this.getAllOperation.getAll();
    }

    @Override
    public Result<EmployeeResponse> getById(UUID uuid) {
        return this.getByIdOperation.getById(uuid);
    }

    @Override
    @Transactional
    public Result<EmployeeResponse> update(UUID uuid, UpdateEmployeeRequest updateEmployeeRequest) {
        Objects.requireNonNull(updateEmployeeRequest);

        return updateOperation.update(uuid, updateEmployeeRequest);
    }
}
