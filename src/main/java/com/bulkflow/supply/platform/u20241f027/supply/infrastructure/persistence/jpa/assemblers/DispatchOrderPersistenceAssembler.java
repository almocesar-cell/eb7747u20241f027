package com.bulkflow.supply.platform.u20241f027.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.u20241f027.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241f027.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;

public final class DispatchOrderPersistenceAssembler {

    private DispatchOrderPersistenceAssembler() {
    }

    public static DispatchOrder toDomain(DispatchOrderPersistenceEntity entity) {
        return new DispatchOrder(
                entity.getId(),
                entity.getSiloId(),
                entity.getProductionLineCode(),
                new MaterialQuantity(entity.getRequestedAmount(), entity.getRequestedUnit()),
                entity.getDispatchStatus(),
                entity.getRequestedAt()
        );
    }

    public static DispatchOrderPersistenceEntity toPersistenceEntity(DispatchOrder domain) {
        var entity = new DispatchOrderPersistenceEntity();
        entity.setId(domain.getId());
        entity.setSiloId(domain.getSiloId());
        entity.setProductionLineCode(domain.getProductionLineCode());
        entity.setRequestedAmount(domain.getRequestedQuantity().amount());
        entity.setRequestedUnit(domain.getRequestedQuantity().unit());
        entity.setDispatchStatus(domain.getDispatchStatus());
        entity.setRequestedAt(domain.getRequestedAt());
        return entity;
    }
}
