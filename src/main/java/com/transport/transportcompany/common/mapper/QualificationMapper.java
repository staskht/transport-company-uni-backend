package com.transport.transportcompany.common.mapper;

import com.transport.transportcompany.dto.qualification.CreateQualificationRequest;
import com.transport.transportcompany.dto.qualification.QualificationResponse;
import com.transport.transportcompany.dto.qualification.UpdateQualificationRequest;
import com.transport.transportcompany.entity.Qualification;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QualificationMapper extends GenericMapper<
        Qualification,
        QualificationResponse,
        CreateQualificationRequest,
        UpdateQualificationRequest> {
}
