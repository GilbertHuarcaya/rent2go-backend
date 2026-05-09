# Rent2Go Backend - Configuration Alignment with GeOps

**Date**: May 9, 2026  
**Status**: Aligned with GeOps conventions while maintaining Rent2Go context

---

## ✅ Alignments Completed

### 1. Application Properties Structure

Aligned with GeOps pattern:
- **application.properties**: Base configuration with placeholder values
  - Uses `spring.datasource.driver-class-name` (set via profiles)
  - Aligned Hibernate naming strategy to `spring.jpa.hibernate.naming.physical-strategy`
  - JWT properties use `authorization.jwt.*` convention (aligned with GeOps)
  - Added Maven property references: `@project.description@`, `@project.version@`
  - Added CORS frontend URLs for dev and prod

- **application-dev.properties**: Development profile
  - Datasource: `jdbc:mysql://localhost:3306/rent2go_db`
  - Credentials: `root:root`
  - Verbose logging for debugging (DEBUG level for rent2go classes)
  - SQL formatting enabled for query inspection

- **application-prod.properties**: Production profile
  - Datasource from environment variable: `${DB_URL}`
  - Credentials from env vars: `${DB_USERNAME}`, `${DB_PASSWORD}`
  - JWT secret from env var: `${JWT_SECRET}`
  - Validation mode (no DDL auto-generation)
  - Compression enabled for HTTP responses

### 2. Hibernate Naming Strategy

**File**: `SnakeCaseWithPluralizedTablePhysicalNamingStrategy.java`

Aligns with GeOps pattern:
- Extends `PhysicalNamingStrategyStandardImpl`
- Converts CamelCase entity names to snake_case table names
- Pluralizes table names using `Pluralize.pluralize()`
- Examples:
  - `User` → `users`
  - `Vehicle` → `vehicles`
  - `BookingReservation` → `booking_reservations`
  - `UserProfile` → `user_profiles`
- Applied globally via `spring.jpa.hibernate.naming.physical-strategy`

### 3. JPA Configuration

**File**: `JpaConfig.java`

Aligns with DDD and GeOps patterns:
- Enables Spring Data JPA repositories for all bounded contexts
- Enables JPA Auditing for audit fields (`@CreatedDate`, `@LastModifiedDate`)
- Repository scanning covers all 5 bounded contexts:
  - `vehicle_catalog`
  - `booking_reservations`
  - `iam`
  - `payments`
  - `community_trust`

### 4. Bounded Context Structure (DDD)

Maintains GeOps architecture pattern per context:
```
bounded_context/
├── application/
│   └── internal/
│       └── services/           # Application services, commands, queries
├── domain/
│   └── model/
│       ├── aggregates/         # Core aggregates and entities
│       ├── commands/           # Commands for CQRS
│       ├── queries/            # Queries for CQRS
│       └── valueobjects/       # Value objects
├── infrastructure/
│   └── persistence/
│       └── jpa/
│           ├── entities/       # JPA entities
│           ├── repositories/   # Spring Data repositories
│           └── configuration/  # Infrastructure config
└── interfaces/
    └── rest/
        ├── controllers/        # REST controllers
        └── resources/          # DTOs/Response objects
```

### 5. Shared Domain Utilities

Location: `shared/infrastructure/`

Includes:
- `BaseAggregateRoot.java` - Base class for all aggregates
- `DomainSpecification.java` - Base class for JPA specifications
- `ValueObject.java` - Base class for value objects
- `JpaConfig.java` - Global JPA configuration
- Naming strategy configuration

---

## 🔧 Configuration Migration Guide

If you're moving from old property names to new ones:

### JWT Configuration Properties

| Old Name (if using) | New Name | Used In |
|---|---|---|
| `app.security.jwt.secret` | `authorization.jwt.secret` | JWT filter, token generation |
| `app.security.jwt.expiration.days` | `authorization.jwt.expiration.days` | JWT token creation |

**Action**: Update any Java classes that read `app.security.jwt.*` properties to use `authorization.jwt.*`

### CORS Configuration

| Profile | Frontend URL Property |
|---|---|
| Development | `frontend.url` (app-dev.properties) |
| Production | `prod.frontend.url` (app-prod.properties) |

**Action**: Update security configuration or CORS filter to read these properties.

---

## 📋 Rent2Go Bounded Contexts

Core contexts implemented (aligning with user stories EP01-EP03):

1. **vehicle-catalog** (EP02 - Catálogo y Búsqueda)
   - Aggregates: Vehicle, Category, Features, Pricing, Availability
   - Entities: Vehicle, VehicleCategory, VehicleFeature
   - Purpose: Inventory management and search

2. **booking-reservations** (EP01 - Reservas y Operaciones)
   - Aggregates: Booking, BookingItem, Insurance, Driver
   - Purpose: Reservation and booking lifecycle
   - Integration: ACL with vehicle-catalog context

3. **iam** (Identity & Access Management)
   - Aggregates: User, Role, Permission, Session, Credential
   - Purpose: Authentication and authorization with JWT

4. **payments** (EP03 - Pagos y Tarificación) - Stub
   - Purpose: Payment processing (implementation pending)

5. **community-trust** - Stub
   - Purpose: Reviews and ratings (implementation pending)

---

## 🚀 Running Rent2Go Backend

### Development Profile
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
# or
java -jar rent2go-backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
```

### Production Profile
```bash
export DB_URL="jdbc:mysql://your-host:3306/rent2go_db"
export DB_USERNAME="your-username"
export DB_PASSWORD="your-password"
export JWT_SECRET="your-secret-key"

java -jar rent2go-backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

---

## 📝 Next Steps

1. **Implement JWT Filter**: Update to use `authorization.jwt.secret` property
2. **Implement CORS Configuration**: Use `frontend.url` / `prod.frontend.url` properties
3. **Create Domain Models**: Implement aggregates for core bounded contexts
4. **Create Application Services**: Add CQRS command/query handlers
5. **Create REST Controllers**: Map endpoints to domain operations
6. **Database Schema**: Generate and verify tables match naming conventions

---

## 🔗 Related Files

- **Shared Pattern Guide**: `.github/agents/_shared/rent2go-bounded-contexts.md`
- **Rent2Go Backend DDD Guidelines**: `.github/instructions/backend-ddd.instructions.md`
- **Spring Boot Configuration**: `.github/instructions/spring-boot.instructions.md`
- **User Stories**: `.github/specifications/user-stories.md`
- **Architecture Diagrams**: `.github/diagrams/*.puml`

---

**Version**: 1.0  
**Aligned With**: GeOps Backend 3.5.7 conventions, Rent2Go bounded contexts
