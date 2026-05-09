package app.web.rtgtechnologies.rent2go.vehicle_catalog.application.internal.services;

import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.aggregates.Vehicle;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.queries.GetAvailableVehiclesQuery;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.queries.GetVehicleDetailsQuery;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.valueobjects.VehicleStatus;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.infrastructure.persistence.jpa.repositories.VehicleRepository;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources.VehicleResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * VehicleQueryService
 * 
 * Query handler for vehicle searches and lookups.
 * Handles read-only queries (GetAvailableVehiclesQuery, GetVehicleDetailsQuery).
 * 
 * CQRS Pattern: Query Handler
 */
@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class VehicleQueryService {

    private final VehicleRepository vehicleRepository;

    /**
     * Handle GetAvailableVehiclesQuery
     * 
     * Retrieves available vehicles with optional filtering by category, price range, and location.
     */
    public List<VehicleResponse> handle(GetAvailableVehiclesQuery query) {
        List<Vehicle> vehicles;

        if (query.minPrice() != null && query.maxPrice() != null) {
            vehicles = vehicleRepository.findAvailableVehiclesByPriceRange(
                VehicleStatus.AVAILABLE,
                BigDecimal.valueOf(query.minPrice()),
                BigDecimal.valueOf(query.maxPrice())
            );
        } else {
            vehicles = vehicleRepository.findByStatus(VehicleStatus.AVAILABLE);
        }

        return vehicles.stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    /**
     * Handle GetVehicleDetailsQuery
     * 
     * Retrieves detailed information about a specific vehicle.
     */
    public VehicleResponse handle(GetVehicleDetailsQuery query) {
        Vehicle vehicle = vehicleRepository.findById(query.vehicleId())
            .orElseThrow(() -> new IllegalArgumentException("Vehicle not found: " + query.vehicleId()));

        return toResponse(vehicle);
    }

    /**
     * Get all available vehicles
     */
    public List<VehicleResponse> getAllAvailableVehicles() {
        return vehicleRepository.findByStatus(VehicleStatus.AVAILABLE).stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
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
