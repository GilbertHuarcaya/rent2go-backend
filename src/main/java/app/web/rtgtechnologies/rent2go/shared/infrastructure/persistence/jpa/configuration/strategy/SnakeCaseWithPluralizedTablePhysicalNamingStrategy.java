package app.web.rtgtechnologies.rent2go.shared.infrastructure.persistence.jpa.configuration.strategy;

import io.github.encryptorcode.pluralize.Pluralize;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

/**
 * Custom Hibernate Naming Strategy
 * 
 * Converts entity names to snake_case and pluralizes table names:
 * - UserProfile -> user_profiles
 * - BookingReservation -> booking_reservations
 * - VehicleFeature -> vehicle_features
 */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy extends PhysicalNamingStrategyStandardImpl {

    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment context) {
        String logicalName = name.getText();
        String snakeCase = camelCaseToSnakeCase(logicalName);
        String pluralized = Pluralize.pluralize(snakeCase);
        return new Identifier(pluralized, name.isQuoted());
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment context) {
        String logicalName = name.getText();
        String snakeCase = camelCaseToSnakeCase(logicalName);
        return new Identifier(snakeCase, name.isQuoted());
    }

    private String camelCaseToSnakeCase(String input) {
        return input.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }
}
