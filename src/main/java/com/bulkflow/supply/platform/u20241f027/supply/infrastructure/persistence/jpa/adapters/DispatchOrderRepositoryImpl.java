package com.bulkflow.supply.platform.u20241f027.supply.infrastructure.persistence.jpa.adapters;

import org.springframework.stereotype.Repository;

@Repository
public class DispatchOrderRepositoryImpl implements DispatchOrderRepository {

    private final DispatchOrderPersistenceRepository persistenceRepository;

    public DispatchOrderRepositoryImpl(DispatchOrderPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public DispatchOrder save(DispatchOrder order) {
        var entity = DispatchOrderPersistenceAssembler.toPersistenceEntity(order);
        var saved = persistenceRepository.saveAndFlush(entity);
        return DispatchOrderPersistenceAssembler.toDomain(saved);
    }
}
