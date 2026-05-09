package app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest;

import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.aggregates.Vehicle;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.queries.GetAvailableVehiclesQuery;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.queries.GetVehicleDetailsQuery;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.services.VehicleCommandService;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.services.VehicleQueryService;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources.CreateVehicleResource;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources.UpdateVehiclePricingResource;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources.VehicleResource;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.transform.CreateVehicleCommandFromResourceAssembler;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.transform.UpdateVehiclePricingCommandFromResourceAssembler;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.transform.VehicleResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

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
@RequestMapping("/api/v1/vehicles")
@AllArgsConstructor
@Tag(name = "Vehicles", description = "Vehicle Catalog Management API")
public class VehicleController {

    private final VehicleCommandService vehicleCommandService;
    private final VehicleQueryService vehicleQueryService;

    /**
     * POST /api/v1/vehicles
     *
     * Register a new vehicle in the catalog.
     */
    @PostMapping
    @Operation(summary = "Register a new vehicle")
    public ResponseEntity<VehicleResource> registerVehicle(
        @RequestBody CreateVehicleResource request
    ) {
        // Convert resource to command using assembler
        var command = CreateVehicleCommandFromResourceAssembler.toCommand(request);

        // Execute command
        Vehicle vehicle = vehicleCommandService.handle(command);

        // Convert entity to resource using assembler
        VehicleResource response = VehicleResourceFromEntityAssembler.toResource(vehicle);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/v1/vehicles/{id}
     *
     * Retrieve details of a specific vehicle.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get vehicle details")
    public ResponseEntity<VehicleResource> getVehicleDetails(
        @PathVariable Long id
    ) {
        GetVehicleDetailsQuery query = new GetVehicleDetailsQuery(id);
        Vehicle vehicle = vehicleQueryService.handle(query);
        VehicleResource response = VehicleResourceFromEntityAssembler.toResource(vehicle);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/v1/vehicles
     *
     * Search for available vehicles with optional filters.
     */
    @GetMapping
    @Operation(summary = "Search available vehicles")
    public ResponseEntity<List<VehicleResource>> searchAvailableVehicles(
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

        List<Vehicle> vehicles = vehicleQueryService.handle(query);
        List<VehicleResource> response = vehicles.stream()
            .map(VehicleResourceFromEntityAssembler::toResource)
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    /**
     * PUT /api/v1/vehicles/{id}/price
     *
     * Update the daily rental price of a vehicle.
     */
    @PutMapping("/{id}/price")
    @Operation(summary = "Update vehicle pricing")
    public ResponseEntity<VehicleResource> updateVehiclePrice(
        @PathVariable Long id,
        @RequestBody UpdateVehiclePricingResource request
    ) {
        // Convert resource to command using assembler
        var command = UpdateVehiclePricingCommandFromResourceAssembler.toCommand(request);

        // Execute command
        Vehicle vehicle = vehicleCommandService.handle(command);

        // Convert entity to resource using assembler
        VehicleResource response = VehicleResourceFromEntityAssembler.toResource(vehicle);

        return ResponseEntity.ok(response);
    }
}
