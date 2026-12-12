package com.bulkflow.supply.platform.u20241f027.supply.application.queryservices;


import com.bulkflow.supply.platform.u20241f027.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u20241f027.supply.domain.model.aggregates.MaterialSilo;

import java.util.List;

public interface MaterialSiloQueryService {
    List<MaterialSilo> handle(GetAllMaterialSilosQuery query);
}
