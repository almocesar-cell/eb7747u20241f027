package com.bulkflow.supply.platform.u20241f027.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.u20241f027.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241f027.supply.domain.repositories.MaterialSiloRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
public class ApplicationReadyEventHandler {

    private final MaterialSiloRepository materialSiloRepository;

    public ApplicationReadyEventHandler(MaterialSiloRepository materialSiloRepository) {
        this.materialSiloRepository = materialSiloRepository;
    }

    @EventListener
    @Transactional
    public void on(ApplicationReadyEvent event) {
        if (materialSiloRepository.count() > 0) {
            return;
        }
        List.of(
                MaterialSilo.create("BF-530001", "PLT01", new MaterialQuantity(new BigDecimal("18000"), "KG")),
                MaterialSilo.create("BF-530002", "PLT02", new MaterialQuantity(new BigDecimal("62.5"), "TON")),
                MaterialSilo.create("BF-530003", "PLT03", new MaterialQuantity(new BigDecimal("0"), "KG")),
                MaterialSilo.create("BF-530004", "PLT04", new MaterialQuantity(new BigDecimal("8750.25"), "KG"))
        ).forEach(materialSiloRepository::save);
    }
}
