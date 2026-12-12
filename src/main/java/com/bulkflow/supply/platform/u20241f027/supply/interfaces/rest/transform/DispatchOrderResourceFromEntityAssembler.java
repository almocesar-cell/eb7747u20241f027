package com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources.DispatchOrderResource;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources.MaterialQuantityResource;

public final class DispatchOrderResourceFromEntityAssembler {

    private DispatchOrderResourceFromEntityAssembler() {
    }

    public static DispatchOrderResource toResourceFromEntity(DispatchOrder entity) {
        return new DispatchOrderResource(
                entity.getId(),
                entity.getSiloId(),
                entity.getProductionLineCode(),
                new MaterialQuantityResource(entity.getRequestedQuantity().amount(), entity.getRequestedQuantity().unit()),
                entity.getRequestedAt(),
                entity.getDispatchStatus().name()
        );
    }
}
