package org.acme.descriminatorentities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("FOO")
public class FooDiscriminatedEntity extends  BaseDiscriminatedEntity {

    public FooDiscriminatedEntity() {
        this.type = Type.FOO;
    }
}
