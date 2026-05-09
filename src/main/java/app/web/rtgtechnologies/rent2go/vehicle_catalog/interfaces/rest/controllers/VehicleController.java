package app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.controllers;

import app.web.rtgtechnologies.rent2go.vehicle_catalog.application.internal.services.VehicleApplicationService;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.application.internal.services.VehicleQueryService;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.commands.RegisterVehicleCommand;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.commands.UpdateVehiclePricingCommand;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.queries.GetAvailableVehiclesQuery;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.queries.GetVehicleDetailsQuery;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources.RegisterVehicleRequest;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources.VehicleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * VehicleController
 * 
 * REST endpoints for vehicle-catalog bounded context.
 * 
 * Hexagonal Architecture: REST adapter (interface) for the domain.
 * Exposes commands and queries as HTTP endpoints.
 * 
 * Base path: /api/v1/vehicles
 */
@RestController
@RequestMapping("/v1/vehicles")
@AllArgsConstructor
@Tag(name = "Vehicles", description = "Vehicle Catalog Management API")
public class VehicleController {

    private final VehicleApplicationService vehicleApplicationService;
    private final VehicleQueryService vehicleQueryService;

    /**
     * POST /v1/vehicles
     * 
     * Register a new vehicle in the catalog.
     */
    @PostMapping
    @Operation(summary = "Register a new vehicle")
    public ResponseEntity<VehicleResponse> registerVehicle(
        @RequestBody RegisterVehicleRequest request
    ) {
        RegisterVehicleCommand command = new RegisterVehicleCommand(
            request.getLicensePlate(),
            request.getMake(),
            request.getModel(),
            request.getYear(),
            request.getVin(),
            request.getDailyPrice(),
            request.getCategoryId(),
            request.getLocation(),
            request.getDescription(),
            request.getSeats(),
            request.getTransmission(),
            request.getFuelType()
        );

        VehicleResponse response = vehicleApplicationService.handle(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /v1/vehicles/{id}
     * 
     * Retrieve details of a specific vehicle.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get vehicle details")
    public ResponseEntity<VehicleResponse> getVehicleDetails(
        @PathVariable Long id
    ) {
        GetVehicleDetailsQuery query = new GetVehicleDetailsQuery(id);
        VehicleResponse response = vehicleQueryService.handle(query);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /v1/vehicles
     * 
     * Search for available vehicles with optional filters.
     */
    @GetMapping
    @Operation(summary = "Search available vehicles")
    public ResponseEntity<List<VehicleResponse>> searchAvailableVehicles(
        @RequestParam(required = false) List<String> categories,
        @RequestParam(required = false) Double minPrice,
        @RequestParam(required = false) Double maxPrice,
        @RequestParam(required = false) String location
    ) {
        GetAvailableVehiclesQuery query = new GetAvailableVehiclesQuery(
            categories,
            minPrice,
            maxPrice,
            location
        );

        List<VehicleResponse> response = vehicleQueryService.handle(query);
        return ResponseEntity.ok(response);
    }

    /**
     * PUT /v1/vehicles/{id}/price
     * 
     * Update the daily rental price of a vehicle.
     */
    @PutMapping("/{id}/price")
    @Operation(summary = "Update vehicle pricing")
    public ResponseEntity<VehicleResponse> updateVehiclePrice(
        @PathVariable Long id,
        @RequestParam java.math.BigDecimal newPrice
    ) {
        UpdateVehiclePricingCommand command = new UpdateVehiclePricingCommand(id, newPrice);
        VehicleResponse response = vehicleApplicationService.handle(command);
        return ResponseEntity.ok(response);
    }
}
