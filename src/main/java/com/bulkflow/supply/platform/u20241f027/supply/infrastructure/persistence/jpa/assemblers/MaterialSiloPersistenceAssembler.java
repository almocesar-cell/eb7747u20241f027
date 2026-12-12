package com.bulkflow.supply.platform.u20241f027.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.MaterialSilo;

public final class MaterialSiloPersistenceAssembler {

    private MaterialSiloPersistenceAssembler() {
    }

    public static MaterialSilo toDomain(MaterialSiloPersistenceEntity entity) {
        return new MaterialSilo(
                entity.getId(),
                entity.getSiloCode(),
                entity.getLocationCode(),
                new MaterialQuantity(entity.getAvailableAmount(), entity.getAvailableUnit()),
                entity.getActiveOrderId(),
                entity.getVersion()
        );
    }

    public static MaterialSiloPersistenceEntity toPersistenceEntity(MaterialSilo domain) {
        var entity = new MaterialSiloPersistenceEntity();
        entity.setId(domain.getId());
        entity.setSiloCode(domain.getSiloCode());
        entity.setLocationCode(domain.getLocationCode());
        entity.setAvailableAmount(domain.getAvailableQuantity().amount());
        entity.setAvailableUnit(domain.getAvailableQuantity().unit());
        entity.setActiveOrderId(domain.getActiveOrderId());
        entity.setVersion(domain.getVersion());
        return entity;
    }
}
