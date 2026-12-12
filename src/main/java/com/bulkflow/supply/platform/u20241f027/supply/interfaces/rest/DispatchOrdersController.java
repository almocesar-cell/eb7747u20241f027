package com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest;

import com.bulkflow.supply.platform.u20241f027.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.bulkflow.supply.platform.u20241f027.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.transform.CreateDispatchOrderCommandFromResourceAssembler;
import com.bulkflow.supply.platform.u20241f027.supply.interfaces.rest.transform.DispatchOrderResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/dispatch-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Dispatch Orders", description = "Dispatch Orders Management Endpoints")
public class DispatchOrdersController {

    private final DispatchOrderCommandService dispatchOrderCommandService;

    public DispatchOrdersController(DispatchOrderCommandService dispatchOrderCommandService) {
        this.dispatchOrderCommandService = dispatchOrderCommandService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Register a dispatch order", description = "Creates a pending dispatch order and updates the associated material silo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Dispatch order created successfully."),
            @ApiResponse(responseCode = "400", description = "Invalid request data."),
            @ApiResponse(responseCode = "404", description = "Material silo not found."),
            @ApiResponse(responseCode = "409", description = "Material silo is unavailable or concurrency conflict."),
            @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient available quantity.")
    })
    public ResponseEntity<?> createDispatchOrder(@RequestBody CreateDispatchOrderResource resource) {
        var command = CreateDispatchOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = dispatchOrderCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                DispatchOrderResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
