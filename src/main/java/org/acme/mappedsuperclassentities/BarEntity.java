package org.acme.mappedsuperclassentities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "bar_entity")
public class BarEntity extends BaseEntity {
}
