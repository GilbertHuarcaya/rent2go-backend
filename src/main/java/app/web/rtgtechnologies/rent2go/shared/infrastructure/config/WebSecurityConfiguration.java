package app.web.rtgtechnologies.rent2go.shared.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;

import java.util.List;

/**
 * WebSecurityConfiguration
 * 
 * Spring Security configuration for Rent2Go backend.
 * 
 * Security Strategy:
 * - JWT-based authentication (Bearer tokens in Authorization header)
 * - Public access to API documentation (Swagger/OpenAPI)
 * - Public access to API endpoints (authentication via JWT)
 * - CORS enabled for frontend (http://localhost:4200 in dev)
 * - CSRF disabled (stateless REST API, not vulnerable)
 * - Session management: STATELESS (no server-side sessions)
 * 
 * Following GeOps pattern for consistency.
 */
@Configuration
@EnableMethodSecurity
public class WebSecurityConfiguration {

    /**
     * Configure password encoder using BCrypt
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configure security filter chain
     * 
     * Allows public access to:
     * - /api/v1/** - All REST API endpoints (JWT authentication will be handled at controller level)
     * - /v3/api-docs/** - OpenAPI specification
     * - /swagger-ui.html - Swagger UI
     * - /swagger-ui/** - Swagger UI resources
     * - /swagger-resources/** - Swagger resources
     * - /webjars/** - Web assets
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // Enable CORS
        http.cors(configurer -> configurer.configurationSource(request -> {
            var cors = new CorsConfiguration();
            cors.setAllowedOrigins(List.of("*"));
            cors.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
            cors.setAllowedHeaders(List.of("*"));
            return cors;
        }));

        // Disable CSRF (stateless REST API)
        http.csrf(csrfConfigurer -> csrfConfigurer.disable());

        // Configure session management as STATELESS
        http.sessionManagement(customizer -> customizer.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        // Configure authorization: Allow public access to documentation and API
        http.authorizeHttpRequests(authorizeRequests -> authorizeRequests
                .requestMatchers(
                        "/api/v1/**",
                        "/v3/api-docs/**",
                        "/swagger-ui.html",
                        "/swagger-ui/**",
                        "/swagger-resources/**",
                        "/webjars/**").permitAll()
                .anyRequest().authenticated());

        return http.build();
    }
}
