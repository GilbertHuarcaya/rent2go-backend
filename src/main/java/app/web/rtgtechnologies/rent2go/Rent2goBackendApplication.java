package app.web.rtgtechnologies.rent2go;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Rent2Go Backend Application
 * 
 * Main entry point for the Rent2Go vehicle rental platform backend.
 * 
 * Architecture: Domain-Driven Design (DDD) with Hexagonal Architecture
 * - Bounded Contexts: vehicle-catalog, booking-reservations, iam, payments, community-trust
 * - Layers per BC: domain (model), application (services), infrastructure (persistence), interfaces (controllers)
 * - Pattern: CQRS-inspired with Commands, Queries, and Event Handling capabilities
 * 
 * Database: MySQL 8.0
 * ORM: Spring Data JPA with Hibernate
 * Authentication: JWT with Spring Security
 * API Documentation: OpenAPI 3.0 / Swagger UI
 */
@SpringBootApplication
@ComponentScan(basePackages = {
    "app.web.rtgtechnologies.rent2go.shared",
    "app.web.rtgtechnologies.rent2go.vehicle_catalog",
    "app.web.rtgtechnologies.rent2go.booking_reservations",
    "app.web.rtgtechnologies.rent2go.iam",
    "app.web.rtgtechnologies.rent2go.payments",
    "app.web.rtgtechnologies.rent2go.community_trust"
})
public class Rent2goBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(Rent2goBackendApplication.class, args);
    }

}
