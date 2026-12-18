package com.transport.transportcompany.service;

import com.transport.transportcompany.common.Error;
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

    private final CreateOperationImpl<
            Employee, UUID, EmployeeCreationContext, EmployeeResponse> creator;

    private final DeleteOperationImpl<Employee, UUID> deletor;

    private final GetAllOperationImpl<Employee, UUID, EmployeeResponse> getall;

    private final GetByIdOperationImpl<Employee, UUID, EmployeeResponse> getbyid;

    private final UpdateOperationImpl<
            Employee, UUID, UpdateEmployeeRequest, EmployeeResponse> updater;

    public EmployeeServiceImpl(
            EmployeeRepository employeeRepository,
            EmployeeMapper mapper,
            CompanyRepository companyRepository,
            EntityFactory<Employee,
                    EmployeeCreationContext> factory) {

        if (companyRepository == null) {
            throw new IllegalArgumentException(
                    "companyRepository cannot be null");
        }

        if(employeeRepository == null) {
            throw new IllegalArgumentException("repository cannot be null");
        }
        if(mapper == null) {
            throw new IllegalArgumentException("mapper cannot be null");
        }

        if(factory == null) {
            throw new IllegalArgumentException("factory cannot be null");
        }

        this.companyRepository = companyRepository;

        this.creator = new CreateOperationImpl<>(
                employeeRepository, factory::create, mapper::toResponse);

        this.deletor = new DeleteOperationImpl<>(employeeRepository);

        this.getall = new GetAllOperationImpl<>(employeeRepository, mapper::toResponse);

        this.getbyid = new GetByIdOperationImpl<>(employeeRepository, mapper::toResponse);

        this.updater = new UpdateOperationImpl<>(
                employeeRepository, mapper::updateEntity, mapper::toResponse);
    }
    @Override
    @Transactional
    public Result<EmployeeResponse> create(CreateEmployeeRequest createEmployeeRequest) {
        Objects.requireNonNull(createEmployeeRequest);

        if(!companyRepository.existsById(createEmployeeRequest.companyId()))
            return Result.failure(
                    Error.notFound(
                            "CompanyNotFound", "Company was not found."));

        var company = companyRepository.getReferenceById(
                createEmployeeRequest.companyId()
        );

        var context = new EmployeeCreationContext(createEmployeeRequest, company);

        return creator.create(context);
    }

    @Override
    @Transactional
    public Result<Void> delete(UUID uuid) {
        return this.deletor.delete(uuid);
    }

    @Override
    public Result<List<EmployeeResponse>> getAll() {
        return this.getall.getAll();
    }

    @Override
    public Result<EmployeeResponse> getById(UUID uuid) {
        return this.getbyid.getById(uuid);
    }

    @Override
    @Transactional
    public Result<EmployeeResponse> update(UUID uuid, UpdateEmployeeRequest updateEmployeeRequest) {
        if (updateEmployeeRequest == null) {
            throw new IllegalArgumentException("updateEmployeeRequest cannot be null");
        }
        if(!companyRepository.existsById(updateEmployeeRequest.companyId()))
            return Result.failure(
                    Error.notFound(
                            "CompanyNotFound", "Company was not found."));

        return updater.update(uuid, updateEmployeeRequest);
    }
}
