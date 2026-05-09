package app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.services;

import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.aggregates.Vehicle;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.commands.RegisterVehicleCommand;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.commands.UpdateVehiclePricingCommand;

/**
 * VehicleCommandService
 *
 * Domain service interface for vehicle command handling.
 * Defines contract for command handlers in the application layer.
 *
 * Hexagonal Architecture: Service port (domain layer interface)
 */
public interface VehicleCommandService {

    /**
     * Register a new vehicle in the catalog
     *
     * @param command RegisterVehicleCommand with vehicle details
     * @return Created Vehicle aggregate
     */
    Vehicle handle(RegisterVehicleCommand command);

    /**
     * Update pricing for a specific vehicle
     *
     * @param command UpdateVehiclePricingCommand with pricing details
     * @return Updated Vehicle aggregate
     */
    Vehicle handle(UpdateVehiclePricingCommand command);
}
