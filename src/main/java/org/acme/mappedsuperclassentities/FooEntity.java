package org.acme.mappedsuperclassentities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "foo_entity")
public class FooEntity extends BaseEntity {
}
