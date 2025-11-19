package com.example.Keycloak_Practice;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthConverter jwtAuthConverter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // disable CSRF
                .cors(cors -> cors.configurationSource(corsConfigurationSource())) // telling Spring Security to use custom CORS configuration for all requests.
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated() // all requests require authentication
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS) // stateless sessions for APIs
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> {
                            jwt.jwtAuthenticationConverter(jwtAuthConverter);
                        })
                );
        // oauth2ResourceServer() -> Configures Spring Boot application as an OAuth2 Resource Server that uses JWT tokens for authentication.
        // When using Keycloak + Spring Boot, our backend service becomes a Resource Server.
        // That means: It receives requests with an access token (JWT); It must validate the token; It must extract user roles/authorities from the token.
        // Spring Security does NOT automatically know how to validate Keycloak JWTs unless enable the resource server.

        // Why ,jwt() => Because OAuth2 Resource Servers can work with: opaque tokens, JWT tokens
        // Keycloak issues JWT tokens, so we must tell Spring to use JWT-based authentication.

        // Why do we need jwt.jwtAuthenticationConverter(jwtAuthConverter)?
        // Keycloak stores roles in: realm_access.roles , resource_access.<client>.roles. Spring Security does NOT read these fields automatically.
        // So our JwtAuthConverter: extracts Keycloak roles, converts them into Spring GrantedAuthority, prefixes them (ex: ROLE_admin), allows @PreAuthorize("hasRole('admin')") to work

        return http.build();
    }

    // creates a bean that returns custom CORS rules
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOrigin("http://localhost:5173"); // Allow requests only from your React frontend
        config.addAllowedHeader("*"); // Allow all headers from the frontend
        config.addAllowedMethod("*"); // Allow all HTTP methods
        config.setAllowCredentials(true); // Allow tokens

        // Apply these rules to every route in the backend
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return source;
    }


}
