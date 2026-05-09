package app.web.rtgtechnologies.rent2go.shared.infrastructure.persistence.jpa.configuration.strategy;

import io.github.encryptorcode.pluralize.Pluralize;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

/**
 * Custom Hibernate Naming Strategy - Aligned with Rent2Go and GeOps conventions
 * 
 * Converts entity names to snake_case and pluralizes table names:
 * - User -> users
 * - Vehicle -> vehicles
 * - BookingReservation -> booking_reservations
 * - UserProfile -> user_profiles
 * - VehicleFeature -> vehicle_features
 * 
 * Follows DDD patterns for bounded contexts and ensures consistency with database schema.
 */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy extends PhysicalNamingStrategyStandardImpl {

    /**
     * Convert entity class name to pluralized snake_case table name
     * Example: VehicleCategory -> vehicle_categories
     */
    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment context) {
        String logicalName = name.getText();
        String snakeCase = camelCaseToSnakeCase(logicalName);
        String pluralized = Pluralize.pluralize(snakeCase);
        return new Identifier(pluralized, name.isQuoted());
    }

    /**
     * Convert entity property names to snake_case column names
     * Example: createdAt -> created_at
     */
    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment context) {
        String logicalName = name.getText();
        String snakeCase = camelCaseToSnakeCase(logicalName);
        return new Identifier(snakeCase, name.isQuoted());
    }

    /**
     * Helper method to convert CamelCase to snake_case
     * Example: MyClassName -> my_class_name
     */
    private String camelCaseToSnakeCase(String input) {
        return input.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }
}
