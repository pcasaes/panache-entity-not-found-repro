package org.acme.descriminatorentities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("BAR")
public class BarDiscriminatedEntity extends BaseDiscriminatedEntity {

    public BarDiscriminatedEntity() {
        this.type = Type.BAR;
    }
}
