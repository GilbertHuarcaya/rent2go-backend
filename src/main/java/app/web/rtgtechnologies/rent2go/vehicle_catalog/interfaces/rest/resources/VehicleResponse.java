package app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * VehicleResponse DTO
 * 
 * Response payload containing vehicle details.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleResponse {

    private Long id;
    private String licensePlate;
    private String make;
    private String model;
    private Integer year;
    private String vin;
    private String status;
    private BigDecimal dailyPrice;
    private String categoryName;
    private String location;
    private String description;
    private Integer seats;
    private String transmission;
    private String fuelType;
    private Instant createdAt;
    private Instant updatedAt;
}
