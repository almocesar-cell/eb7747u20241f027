package com.bulkflow.supply.platform.u20241f027.supply.application.internal.queryservices;

import com.bulkflow.supply.platform.u20241f027.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u20241f027.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241f027.supply.domain.repositories.MaterialSiloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaterialSiloQueryServiceImpl implements MaterialSiloQueryService {

    private final MaterialSiloRepository materialSiloRepository;

    public MaterialSiloQueryServiceImpl(MaterialSiloRepository materialSiloRepository) {
        this.materialSiloRepository = materialSiloRepository;
    }

    @Override
    public List<MaterialSilo> handle(GetAllMaterialSilosQuery query) {
        return materialSiloRepository.findAll();
    }
}
