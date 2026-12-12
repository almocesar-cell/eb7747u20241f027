package com.bulkflow.supply.platform.u20241f027.supply.domain.repositories;

import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.MaterialSilo;

import java.util.List;
import java.util.Optional;

public interface MaterialSiloRepository {
    List<MaterialSilo> findAll();
    Optional<MaterialSilo> findById(Long id);
    MaterialSilo save(MaterialSilo silo);
    long count();
}
