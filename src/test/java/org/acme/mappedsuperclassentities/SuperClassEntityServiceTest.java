package org.acme.mappedsuperclassentities;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@QuarkusTest
class SuperClassEntityServiceTest {

    @Inject
    SuperClassEntityService service;

    @Test
    void createFoo() {
        FooEntity entity = service.createFoo("test-field");

        assertNotNull(entity);
        assertNotNull(entity.id);
        assertEquals("test-field", entity.field);
    }

    @Test
    void createBar() {
        BarEntity entity = service.createBar("test-field");

        assertNotNull(entity);
        assertNotNull(entity.id);
        assertEquals("test-field", entity.field);
    }
}