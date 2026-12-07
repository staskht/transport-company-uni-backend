package com.transport.transportcompany.common.mapper;

import com.transport.transportcompany.common.mapper.company.CompanyReferenceMapper;
import com.transport.transportcompany.dto.employee.CreateEmployeeRequest;
import com.transport.transportcompany.dto.employee.EmployeeResponse;
import com.transport.transportcompany.dto.employee.UpdateEmployeeRequest;
import com.transport.transportcompany.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(
        componentModel = "spring",
        uses = CompanyReferenceMapper.class
)
public interface EmployeeMapper{

    @Mapping(
            source = "companyId",
            target = "company",
            qualifiedByName = "toCompanyReference"
    )
    Employee toEntity(CreateEmployeeRequest request);

    @Mapping(source = "company.id", target = "companyId")
    EmployeeResponse toResponse(Employee employee);

    @Mapping(target = "id", ignore = true)
    @Mapping(
            source = "companyId",
            target = "company",
            qualifiedByName = "toCompanyReference"
    )
    void updateEntity(
            UpdateEmployeeRequest request,
            @MappingTarget Employee employee
    );
}
