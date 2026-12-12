package com.bulkflow.supply.platform.u20241f027.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.u20241f027.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241f027.supply.domain.exceptions.SupplyDomainException;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.u20241f027.supply.domain.repositories.MaterialSiloRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class DispatchOrderCreatedEventHandler {

    private final MaterialSiloRepository materialSiloRepository;

    public DispatchOrderCreatedEventHandler(MaterialSiloRepository materialSiloRepository) {
        this.materialSiloRepository = materialSiloRepository;
    }

    @EventListener
    public void on(DispatchOrderCreatedEvent event) {
        var silo = materialSiloRepository.findById(event.siloId())
                .orElseThrow(() -> new SupplyDomainException(
                        ApplicationError.notFound("material_silo", String.valueOf(event.siloId()))));

        if (event.orderId().equals(silo.getActiveOrderId())) {
            return;
        }

        silo.assignDispatchOrder(event.orderId(), event.requestedQuantity());
        materialSiloRepository.save(silo);
    }
}
