package com.bulkflow.supply.platform.u20241f027.supply.application.commands;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateDispatchOrderCommand(
        Long siloId,
        String productionLineCode,
        BigDecimal amount,
        String unit,
        LocalDateTime requestedAt
) {
}
