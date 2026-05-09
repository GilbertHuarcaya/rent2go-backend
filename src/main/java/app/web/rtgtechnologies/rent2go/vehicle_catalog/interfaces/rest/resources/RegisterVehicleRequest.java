package app.web.rtgtechnologies.rent2go.vehicle_catalog.interfaces.rest.resources;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * RegisterVehicleRequest DTO
 * 
 * Request payload for registering a new vehicle in the catalog.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterVehicleRequest {

    private String licensePlate;
    private String make;
    private String model;
    private Integer year;
    private String vin;
    private BigDecimal dailyPrice;
    private Long categoryId;
    private String location;
    private String description;
    private Integer seats;
    private String transmission;
    private String fuelType;
}
