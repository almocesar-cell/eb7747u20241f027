package com.bulkflow.supply.platform.u20241f027.supply.application.commandservices;

import com.bulkflow.supply.platform.u20241f027.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241f027.shared.application.result.Result;
import com.bulkflow.supply.platform.u20241f027.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.DispatchOrder;

public interface DispatchOrderCommandService {
    Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command);
}
