package app.web.rtgtechnologies.rent2go.vehicle_catalog.application.internal.services;

import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.aggregates.Vehicle;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.aggregates.VehicleCategory;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.commands.RegisterVehicleCommand;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.commands.UpdateVehiclePricingCommand;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.valueobjects.VehicleStatus;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.infrastructure.persistence.jpa.repositories.VehicleCategoryRepository;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.infrastructure.persistence.jpa.repositories.VehicleRepository;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources.VehicleResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

/**
 * VehicleApplicationService
 * 
 * Application service that handles commands for vehicle operations.
 * Orchestrates between domain logic and persistence layer (Command Handler).
 * 
 * CQRS Pattern: Command Handler that processes RegisterVehicleCommand and UpdateVehiclePricingCommand
 */
@Service
@AllArgsConstructor
@Transactional
public class VehicleApplicationService {

    private final VehicleRepository vehicleRepository;
    private final VehicleCategoryRepository vehicleCategoryRepository;

    /**
     * Handle RegisterVehicleCommand
     * 
     * Creates and persists a new vehicle in the catalog.
     */
    public VehicleResponse handle(RegisterVehicleCommand command) {
        // Validate vehicle doesn't already exist
        if (vehicleRepository.findByLicensePlate(command.licensePlate()).isPresent()) {
            throw new IllegalArgumentException("Vehicle with license plate already exists: " + command.licensePlate());
        }

        if (vehicleRepository.findByVin(command.vin()).isPresent()) {
            throw new IllegalArgumentException("Vehicle with VIN already exists: " + command.vin());
        }

        // Fetch category
        VehicleCategory category = vehicleCategoryRepository.findById(command.categoryId())
            .orElseThrow(() -> new IllegalArgumentException("Category not found: " + command.categoryId()));

        // Create and save vehicle
        Vehicle vehicle = Vehicle.builder()
            .licensePlate(command.licensePlate())
            .make(command.make())
            .model(command.model())
            .year(command.year())
            .vin(command.vin())
            .status(VehicleStatus.AVAILABLE)
            .dailyPrice(command.dailyPrice())
            .category(category)
            .location(command.location())
            .description(command.description())
            .seats(command.seats())
            .transmission(command.transmission())
            .fuelType(command.fuelType())
            .build();

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return toResponse(savedVehicle);
    }

    /**
     * Handle UpdateVehiclePricingCommand
     * 
     * Updates the daily price of an existing vehicle.
     */
    public VehicleResponse handle(UpdateVehiclePricingCommand command) {
        Vehicle vehicle = vehicleRepository.findById(command.vehicleId())
            .orElseThrow(() -> new IllegalArgumentException("Vehicle not found: " + command.vehicleId()));

        vehicle.updateDailyPrice(command.newDailyPrice());
        Vehicle updated = vehicleRepository.save(vehicle);

        return toResponse(updated);
    }

    /**
     * Convert Vehicle entity to VehicleResponse DTO
     */
    private VehicleResponse toResponse(Vehicle vehicle) {
        return VehicleResponse.builder()
            .id(vehicle.getId())
            .licensePlate(vehicle.getLicensePlate())
            .make(vehicle.getMake())
            .model(vehicle.getModel())
            .year(vehicle.getYear())
            .vin(vehicle.getVin())
            .status(vehicle.getStatus().toString())
            .dailyPrice(vehicle.getDailyPrice())
            .categoryName(vehicle.getCategory().getName())
            .location(vehicle.getLocation())
            .description(vehicle.getDescription())
            .seats(vehicle.getSeats())
            .transmission(vehicle.getTransmission())
            .fuelType(vehicle.getFuelType())
            .createdAt(vehicle.getCreatedAt())
            .updatedAt(vehicle.getUpdatedAt())
            .build();
    }
}
