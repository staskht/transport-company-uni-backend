package com.transport.transportcompany.common.mapper;

import org.mapstruct.MappingTarget;

public interface CrudMapper <Entity, Response, Create, Update>{
    Response toResponse(Entity entity);

    Entity toEntity(Create request);

    void updateEntity(
            Update request,
            @MappingTarget Entity entity
    );
}
