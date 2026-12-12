package com.bulkflow.supply.platform.u20241f027.supply.infrastructure.persistence.jpa.adapters;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MaterialSiloRepositoryImpl implements MaterialSiloRepository {

    private final MaterialSiloPersistenceRepository persistenceRepository;

    public MaterialSiloRepositoryImpl(MaterialSiloPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public List<MaterialSilo> findAll() {
        return persistenceRepository.findAll().stream()
                .map(MaterialSiloPersistenceAssembler::toDomain)
                .toList();
    }

    @Override
    public Optional<MaterialSilo> findById(Long id) {
        return persistenceRepository.findById(id)
                .map(MaterialSiloPersistenceAssembler::toDomain);
    }

    @Override
    public MaterialSilo save(MaterialSilo silo) {
        var entity = MaterialSiloPersistenceAssembler.toPersistenceEntity(silo);
        var saved = persistenceRepository.saveAndFlush(entity);
        return MaterialSiloPersistenceAssembler.toDomain(saved);
    }

    @Override
    public long count() {
        return persistenceRepository.count();
    }
}
