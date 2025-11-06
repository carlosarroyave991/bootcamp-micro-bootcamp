package com.bootcamp.micro.bootcamp.infraestructure.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                        .pathMatchers(HttpMethod.POST, "/api/bootcamp").hasRole("admin")
                        .pathMatchers(HttpMethod.POST, "/api/bootcamp/*/capacities").hasRole("admin")
                        .pathMatchers(HttpMethod.GET, "/api/bootcamp/*/capacities").hasAnyRole("admin","participant","tutor")
                        .pathMatchers(HttpMethod.GET, "/api/capacity-bootcamps").hasAnyRole("admin","participant","tutor")
                        .pathMatchers(HttpMethod.GET, "/api/capacity-bootcamp/*").hasAnyRole("admin","participant","tutor")
                        .pathMatchers(HttpMethod.DELETE, "/api/capacity-bootcamp/*").hasAnyRole("admin")
                        .anyExchange().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, SecurityWebFiltersOrder.AUTHENTICATION)
                .build();
    }
}