package com.bulkflow.supply.platform.u20241f027.supply.application.commandservices;

public interface DispatchOrderCommandService {
    Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command);
}
