package org.acme.mappedsuperclassentities;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class SuperClassEntityService {

    @Inject
    EntityRepository entityRepository;

    public FooEntity createFoo(String field) {
        FooEntity entity = new FooEntity();
        entity.id = java.util.UUID.randomUUID();
        entity.field = field;
        entityRepository.persist(entity);
        return entity;
    }

    public BarEntity createBar(String field) {
        BarEntity entity = new BarEntity();
        entity.id = java.util.UUID.randomUUID();
        entity.field = field;
        entityRepository.persist(entity);
        return entity;
    }
}
