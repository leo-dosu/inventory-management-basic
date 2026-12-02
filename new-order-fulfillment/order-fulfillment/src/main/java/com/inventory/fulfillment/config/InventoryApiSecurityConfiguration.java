package com.inventory.fulfillment.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.UUID;

/**
 * Access rules for the Inventory API only (/api/inventory/**). The shared SecurityConfiguration is not changed.
 * Reading needs USER or ADMIN, changing stock needs ADMIN. Passwords come from environment variables.
 */
@Configuration
public class InventoryApiSecurityConfiguration {

    @Bean
    @Order(1)
    SecurityFilterChain inventoryApiSecurity(HttpSecurity http) throws Exception {
        return http
                .securityMatcher("/api/inventory/**")
                .authorizeHttpRequests(a -> a
                        .requestMatchers(HttpMethod.GET, "/api/inventory/**").hasAnyRole("USER", "ADMIN")
                        .anyRequest().hasRole("ADMIN"))
                .httpBasic(Customizer.withDefaults())
                .csrf(c -> c.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();
    }

    @Bean
    UserDetailsService inventoryUsers() {
        PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
        return new InMemoryUserDetailsManager(
                User.withUsername("stockadmin")
                        .password(encoder.encode(secret("INVENTORY_ADMIN_PASSWORD")))
                        .roles("ADMIN").build(),
                User.withUsername("stockviewer")
                        .password(encoder.encode(secret("INVENTORY_USER_PASSWORD")))
                        .roles("USER").build());
    }

    /** Reads a password from the environment. If it is not set, a random one is used so nobody can log in. */
    private static String secret(String variable) {
        String value = System.getenv(variable);
        return (value == null || value.isBlank()) ? UUID.randomUUID().toString() : value;
    }
}
