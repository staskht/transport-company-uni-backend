package com.transport.transportcompany.common.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

public interface GenericMapper<Entity, Response, Create, Update>{
    Response toResponse(Entity entity);

    Entity toEntity(Create request);

    void updateEntity(
            Update request,
            @MappingTarget Entity entity
    );
}
