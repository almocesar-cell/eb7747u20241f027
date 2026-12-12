package com.bulkflow.supply.platform.u20241f027.supply.domain.model.events;

import java.time.LocalDateTime;

public record DispatchOrderCreatedEvent(
        Long siloId,
        Long orderId,
        MaterialQuantity requestedQuantity,
        LocalDateTime requestedAt
) {
}
