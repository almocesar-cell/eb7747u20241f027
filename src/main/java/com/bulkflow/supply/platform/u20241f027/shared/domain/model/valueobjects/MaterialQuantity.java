package com.bulkflow.supply.platform.u20241f027.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Set;

public record MaterialQuantity(BigDecimal amount, String unit) {

    private static final Set<String> VALID_UNITS = Set.of("KG", "TON");
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public MaterialQuantity {
        if (amount == null) {
            throw new IllegalArgumentException("Amount is required.");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount must be non-negative.");
        }
        BigDecimal normalized = amount.stripTrailingZeros();
        if (normalized.scale() > 2) {
            throw new IllegalArgumentException("Amount must have at most 2 decimal places.");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("Amount exceeds DECIMAL(15,2) limit.");
        }
        if (unit == null || !VALID_UNITS.contains(unit)) {
            throw new IllegalArgumentException("Unit must be KG or TON.");
        }
    }

    public MaterialQuantity subtract(MaterialQuantity other) {
        if (other == null) {
            throw new IllegalArgumentException("Quantity to subtract is required.");
        }
        if (!this.unit.equals(other.unit)) {
            throw new IllegalArgumentException("Units do not match.");
        }
        BigDecimal result = this.amount.subtract(other.amount);
        if (result.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Resulting quantity cannot be negative.");
        }
        return new MaterialQuantity(result, this.unit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MaterialQuantity that)) return false;
        return this.amount.compareTo(that.amount) == 0 && Objects.equals(this.unit, that.unit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.amount.stripTrailingZeros(), this.unit);
    }
}