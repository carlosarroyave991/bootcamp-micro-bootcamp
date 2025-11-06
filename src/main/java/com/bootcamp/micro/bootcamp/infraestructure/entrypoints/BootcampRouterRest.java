package com.bootcamp.micro.bootcamp.infraestructure.entrypoints;

import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.handler.BootcampHandlerImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class BootcampRouterRest {
    
    @Bean
    public RouterFunction<ServerResponse> bootcampRoutes(BootcampHandlerImpl handler) {
        return RouterFunctions.route()
                .POST("/api/bootcamp", accept(MediaType.APPLICATION_JSON), handler::registerBootcamp)
                .POST("/api/bootcamp/{id}/capacities", accept(MediaType.APPLICATION_JSON), handler::associateBootcamps)
                .GET("/api/bootcamp/{id}/capacities", accept(MediaType.APPLICATION_JSON), handler::getCapacitiesByBootcamp)
                .build();
    }
}