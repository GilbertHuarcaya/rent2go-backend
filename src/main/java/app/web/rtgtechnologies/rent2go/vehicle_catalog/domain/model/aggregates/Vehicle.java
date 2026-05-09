package app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.aggregates;

import app.web.rtgtechnologies.rent2go.shared.domain.BaseAggregateRoot;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.valueobjects.Location;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.valueobjects.PricePerDay;
import app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.valueobjects.VehicleStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Vehicle Aggregate Root
 * 
 * Core entity for the vehicle-catalog bounded context.
 * Represents a vehicle available for rental in the Rent2Go platform.
 * 
 * Invariants:
 * - license_plate must be unique
 * - daily_price must be > 0
 * - status must be one of the valid VehicleStatus values
 * - vehicle must have a category
 */
@Entity
@Table(name = "vehicles")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle extends BaseAggregateRoot<Long> {

    @Column(unique = true, nullable = false, length = 20)
    private String licensePlate;

    @Column(nullable = false, length = 50)
    private String make;

    @Column(nullable = false, length = 50)
    private String model;

    @Column(nullable = false)
    private Integer year;

    @Column(unique = true, nullable = false, length = 50)
    private String vin;

    @Column(nullable = false, length = 15)
    @Enumerated(EnumType.STRING)
    private VehicleStatus status;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private VehicleCategory category;

    @Column(length = 100)
    private String location;

    @Column(length = 500)
    private String description;

    @Column(name = "seats", nullable = false)
    private Integer seats;

    @Column(name = "transmission", length = 20)
    private String transmission;

    @Column(name = "fuel_type", length = 20)
    private String fuelType;

    // ========== Business Logic ==========

    public boolean isAvailable() {
        return VehicleStatus.AVAILABLE == this.status;
    }

    public void makeAvailable() {
        if (this.status != VehicleStatus.RENTED && this.status != VehicleStatus.MAINTENANCE) {
            this.status = VehicleStatus.AVAILABLE;
        }
    }

    public void markAsRented() {
        if (this.isAvailable()) {
            this.status = VehicleStatus.RENTED;
        } else {
            throw new IllegalStateException("Vehicle must be available to rent");
        }
    }

    public void markAsMaintenanceRequired() {
        this.status = VehicleStatus.MAINTENANCE;
    }

    public void updateDailyPrice(BigDecimal newPrice) {
        if (newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        this.dailyPrice = newPrice;
    }

    public void retire() {
        this.status = VehicleStatus.RETIRED;
    }
}
