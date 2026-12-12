package com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20241f027.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.u20241f027.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.valueobjects.DispatchStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

@Getter
public class DispatchOrder extends AbstractDomainAggregateRoot<DispatchOrder> {

    private static final Pattern PRODUCTION_LINE_PATTERN = Pattern.compile("^[A-Z]{3}\\d{3}$");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private final Long id;
    private final Long siloId;
    private final String productionLineCode;
    private final MaterialQuantity requestedQuantity;
    private final DispatchStatus dispatchStatus;
    private final LocalDateTime requestedAt;

    public DispatchOrder(Long id, Long siloId, String productionLineCode, MaterialQuantity requestedQuantity, DispatchStatus dispatchStatus, LocalDateTime requestedAt) {
        if (siloId == null || siloId <= 0) {
            throw new IllegalArgumentException("siloId must be a positive number.");
        }
        if (productionLineCode == null || !PRODUCTION_LINE_PATTERN.matcher(productionLineCode).matches()) {
            throw new IllegalArgumentException("productionLineCode must match 3 uppercase letters followed by 3 digits.");
        }
        if (requestedQuantity == null || requestedQuantity.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("requestedQuantity must be strictly positive.");
        }
        if (dispatchStatus == null) {
            throw new IllegalArgumentException("dispatchStatus is required.");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("requestedAt cannot be null or in the future.");
        }
        this.id = id;
        this.siloId = siloId;
        this.productionLineCode = productionLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = dispatchStatus;
        this.requestedAt = requestedAt;
    }

    public static DispatchOrder create(Long siloId, String productionLineCode, MaterialQuantity requestedQuantity, LocalDateTime requestedAt) {
        return new DispatchOrder(null, siloId, productionLineCode, requestedQuantity, DispatchStatus.PENDING, requestedAt);
    }

    public void registerCreatedEvent() {
        registerDomainEvent(new DispatchOrderCreatedEvent(this.siloId, this.id, this.requestedQuantity, this.requestedAt));
    }
}