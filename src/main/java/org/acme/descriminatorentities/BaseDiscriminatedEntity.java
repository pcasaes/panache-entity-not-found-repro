package org.acme.descriminatorentities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "discriminated_entity")
@DiscriminatorColumn(name = "type")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class BaseDiscriminatedEntity {

    public enum Type {
        FOO,
        BAR
    }


    @Id
    @Column(name = "id", nullable = false)
    public UUID id;


    @Column(name = "type", insertable = false, updatable = false, nullable = false)
    @Enumerated(EnumType.STRING)
    public Type type;
}
