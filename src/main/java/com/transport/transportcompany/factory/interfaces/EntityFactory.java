package com.transport.transportcompany.factory.interfaces;

public interface EntityFactory<Entity, CRequest> {
    Entity create(CRequest request);
}
