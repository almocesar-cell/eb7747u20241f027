package com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u20241f027.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources.CreateDispatchOrderResource;

public final class CreateDispatchOrderCommandFromResourceAssembler {

    private CreateDispatchOrderCommandFromResourceAssembler() {
    }

    public static CreateDispatchOrderCommand toCommandFromResource(CreateDispatchOrderResource resource) {
        var amount = resource.requestedQuantity() != null ? resource.requestedQuantity().amount() : null;
        var unit = resource.requestedQuantity() != null ? resource.requestedQuantity().unit() : null;
        return new CreateDispatchOrderCommand(
                resource.siloId(),
                resource.productionLineCode(),
                amount,
                unit,
                resource.requestedAt()
        );
    }
}
