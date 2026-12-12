package com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources;

public record MaterialSiloResource(
        Long id,
        String siloCode,
        String locationCode,
        MaterialQuantityResource availableQuantity,
        Long activeOrderId,
        String siloStatus
) {
}
