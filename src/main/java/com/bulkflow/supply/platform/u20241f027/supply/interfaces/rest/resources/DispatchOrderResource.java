package com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record DispatchOrderResource(
        Long id,
        Long siloId,
        String productionLineCode,
        MaterialQuantityResource requestedQuantity,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt,
        String dispatchStatus
) {
}
