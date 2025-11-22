package org.acme.descriminatorentities;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class DiscriminatedEntityServiceTest {

    @Inject
    DiscriminatedEntityService service;

    @Test
    void createFoo() {
        var foo = service.createFoo();
        assertNotNull(foo);
        assertNotNull(foo.id);
        assertEquals(BaseDiscriminatedEntity.Type.FOO, foo.type);
    }

    @Test
    void createBar() {
        var bar = service.createBar();
        assertNotNull(bar);
        assertNotNull(bar.id);
        assertEquals(BaseDiscriminatedEntity.Type.BAR, bar.type);
    }
}