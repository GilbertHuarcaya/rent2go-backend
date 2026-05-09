package app.web.rtgtechnologies.rent2go.vehicle_catalog.domain.model.valueobjects;

import app.web.rtgtechnologies.rent2go.shared.domain.ValueObject;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;

/**
 * VehicleStatus Value Object
 * 
 * Represents the status of a vehicle in the catalog.
 * - AVAILABLE: ready for rental
 * - RENTED: currently booked
 * - MAINTENANCE: under maintenance
 * - RETIRED: no longer available for rental
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleStatus extends ValueObject {

    private String status;

    public static VehicleStatus AVAILABLE() {
        return new VehicleStatus("AVAILABLE");
    }

    public static VehicleStatus RENTED() {
        return new VehicleStatus("RENTED");
    }

    public static VehicleStatus MAINTENANCE() {
        return new VehicleStatus("MAINTENANCE");
    }

    public static VehicleStatus RETIRED() {
        return new VehicleStatus("RETIRED");
    }

    public boolean isAvailable() {
        return "AVAILABLE".equals(this.status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VehicleStatus that = (VehicleStatus) o;
        return Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status);
    }
}
