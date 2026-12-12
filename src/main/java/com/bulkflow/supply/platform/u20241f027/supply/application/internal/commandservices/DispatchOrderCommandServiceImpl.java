package com.bulkflow.supply.platform.u20241f027.supply.application.internal.commandservices;

import com.bulkflow.supply.platform.u20241f027.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241f027.shared.application.result.Result;
import com.bulkflow.supply.platform.u20241f027.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241f027.shared.infrastructure.events.DomainEventPublisher;
import com.bulkflow.supply.platform.u20241f027.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20241f027.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u20241f027.supply.domain.exceptions.SupplyDomainException;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241f027.supply.domain.repositories.DispatchOrderRepository;
import com.bulkflow.supply.platform.u20241f027.supply.domain.repositories.MaterialSiloRepository;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

@Service
public class DispatchOrderCommandServiceImpl implements DispatchOrderCommandService {

    private final DispatchOrderRepository dispatchOrderRepository;
    private final MaterialSiloRepository materialSiloRepository;
    private final DomainEventPublisher domainEventPublisher;

    public DispatchOrderCommandServiceImpl(
            DispatchOrderRepository dispatchOrderRepository,
            MaterialSiloRepository materialSiloRepository,
            DomainEventPublisher domainEventPublisher) {
        this.dispatchOrderRepository = dispatchOrderRepository;
        this.materialSiloRepository = materialSiloRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    @Transactional
    public Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command) {
        MaterialQuantity requestedQuantity;
        DispatchOrder order;
        try {
            requestedQuantity = new MaterialQuantity(command.amount(), command.unit());
            order = DispatchOrder.create(command.siloId(), command.productionLineCode(), requestedQuantity, command.requestedAt());
        } catch (IllegalArgumentException ex) {
            return Result.failure(ApplicationError.validationError("dispatch-order", ex.getMessage()));
        }

        var siloOptional = materialSiloRepository.findById(command.siloId());
        if (siloOptional.isEmpty()) {
            return Result.failure(ApplicationError.notFound("material_silo", String.valueOf(command.siloId())));
        }

        var silo = siloOptional.get();
        if (!silo.isEligibleForDispatch()) {
            return Result.failure(ApplicationError.conflict("material_silo", "Material silo is unavailable."));
        }
        if (!silo.getAvailableQuantity().unit().equals(requestedQuantity.unit())) {
            return Result.failure(new ApplicationError("UNIT_MISMATCH", "Requested quantity unit does not match silo unit."));
        }
        if (requestedQuantity.amount().compareTo(silo.getAvailableQuantity().amount()) > 0) {
            return Result.failure(new ApplicationError("INSUFFICIENT_QUANTITY", "Insufficient available material quantity."));
        }

        try {
            var savedOrder = dispatchOrderRepository.save(order);
            savedOrder.registerCreatedEvent();
            domainEventPublisher.publishAndClearEvents(savedOrder);
            return Result.success(savedOrder);
        } catch (SupplyDomainException ex) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ex.getError());
        }
    }
}
