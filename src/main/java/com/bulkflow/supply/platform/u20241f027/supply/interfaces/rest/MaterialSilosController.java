package com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest;

import com.bulkflow.supply.platform.u20241f027.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u20241f027.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources.MaterialSiloResource;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.transform.MaterialSiloResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/material-silos", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Material Silos", description = "Material Silos Query Endpoints")
public class MaterialSilosController {

    private final MaterialSiloQueryService materialSiloQueryService;

    public MaterialSilosController(MaterialSiloQueryService materialSiloQueryService) {
        this.materialSiloQueryService = materialSiloQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all material silos", description = "Returns all material silos with calculated status and available quantity.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Material silos retrieved successfully.")
    })
    public ResponseEntity<List<MaterialSiloResource>> getAllMaterialSilos() {
        var silos = materialSiloQueryService.handle(new GetAllMaterialSilosQuery());
        var resources = silos.stream()
                .map(MaterialSiloResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
