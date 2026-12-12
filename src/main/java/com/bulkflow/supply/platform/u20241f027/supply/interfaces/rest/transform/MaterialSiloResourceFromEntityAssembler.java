package com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources.MaterialQuantityResource;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources.MaterialSiloResource;

public final class MaterialSiloResourceFromEntityAssembler {

    private MaterialSiloResourceFromEntityAssembler() {
    }

    public static MaterialSiloResource toResourceFromEntity(MaterialSilo entity) {
        return new MaterialSiloResource(
                entity.getId(),
                entity.getSiloCode(),
                entity.getLocationCode(),
                new MaterialQuantityResource(entity.getAvailableQuantity().amount(), entity.getAvailableQuantity().unit()),
                entity.getActiveOrderId(),
                entity.getSiloStatus().name()
        );
    }
}
