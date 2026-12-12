package com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20241f027.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241f027.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.u20241f027.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241f027.supply.domain.exceptions.SupplyDomainException;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.valueobjects.SiloStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.regex.Pattern;

@Getter
public class MaterialSilo extends AbstractDomainAggregateRoot<MaterialSilo> {

    private static final Pattern SILO_CODE_PATTERN = Pattern.compile("^BF-\\d{6}$");

    private final Long id;
    private final String siloCode;
    private final String locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderId;
    private final Long version;

    public MaterialSilo(Long id, String siloCode, String locationCode, MaterialQuantity availableQuantity, Long activeOrderId, Long version) {
        if (siloCode == null || !SILO_CODE_PATTERN.matcher(siloCode).matches()) {
            throw new IllegalArgumentException("Invalid siloCode format.");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("locationCode is required.");
        }
        if (availableQuantity == null) {
            throw new IllegalArgumentException("availableQuantity is required.");
        }
        this.id = id;
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }

    public static MaterialSilo create(String siloCode, String locationCode, MaterialQuantity availableQuantity) {
        return new MaterialSilo(null, siloCode, locationCode, availableQuantity, null, null);
    }

    public SiloStatus getSiloStatus() {
        if (availableQuantity.amount().compareTo(BigDecimal.ZERO) > 0 && activeOrderId == null) {
            return SiloStatus.AVAILABLE;
        }
        return SiloStatus.UNAVAILABLE;
    }

    public boolean isEligibleForDispatch() {
        return getSiloStatus() == SiloStatus.AVAILABLE;
    }

    public void assignDispatchOrder(Long orderId, MaterialQuantity requestedQuantity) {
        if (!isEligibleForDispatch()) {
            throw new SupplyDomainException(ApplicationError.conflict("material_silo", "Material silo is unavailable."));
        }
        if (!this.availableQuantity.unit().equals(requestedQuantity.unit())) {
            throw new SupplyDomainException(new ApplicationError("UNIT_MISMATCH", "Requested quantity unit does not match silo unit."));
        }
        if (requestedQuantity.amount().compareTo(this.availableQuantity.amount()) > 0) {
            throw new SupplyDomainException(new ApplicationError("INSUFFICIENT_QUANTITY", "Insufficient available material quantity."));
        }
        this.availableQuantity = this.availableQuantity.subtract(requestedQuantity);
        this.activeOrderId = orderId;
    }
}
