package org.acme.descriminatorentities;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DiscriminatedEntityService {

    @Inject
    DiscriminatedEntityRepository repository;

    public FooDiscriminatedEntity createFoo() {
        FooDiscriminatedEntity entity = new FooDiscriminatedEntity();
        entity.id = java.util.UUID.randomUUID();
        repository.persist(entity);
        return entity;
    }

    public BarDiscriminatedEntity createBar() {
        BarDiscriminatedEntity entity = new BarDiscriminatedEntity();
        entity.id = java.util.UUID.randomUUID();
        repository.persist(entity);
        return entity;
    }
}
