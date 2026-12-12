package com.bulkflow.supply.platform.u20241f027.supply.domain.exceptions;

import com.bulkflow.supply.platform.u20241f027.shared.application.result.ApplicationError;
import lombok.Getter;

@Getter
public class SupplyDomainException extends RuntimeException {
    private final ApplicationError error;

    public SupplyDomainException(ApplicationError error) {
        super(error.message());
        this.error = error;
    }
}
