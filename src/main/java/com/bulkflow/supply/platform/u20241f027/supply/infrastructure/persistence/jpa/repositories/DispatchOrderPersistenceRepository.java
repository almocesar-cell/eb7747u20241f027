package com.bulkflow.supply.platform.u20241f027.supply.infrastructure.persistence.jpa.repositories;

import com.bulkflow.supply.platform.u20241f027.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DispatchOrderPersistenceRepository extends JpaRepository<DispatchOrderPersistenceEntity, Long> {
}
