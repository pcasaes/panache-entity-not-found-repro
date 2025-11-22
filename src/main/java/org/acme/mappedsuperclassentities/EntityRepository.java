package org.acme.mappedsuperclassentities;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;

import java.util.UUID;

public interface EntityRepository extends PanacheRepositoryBase<BaseEntity, UUID> {
}
