package org.acme.descriminatorentities;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;

import java.util.UUID;

public interface DiscriminatedEntityRepository extends PanacheRepositoryBase<BaseDiscriminatedEntity, UUID> {
}
