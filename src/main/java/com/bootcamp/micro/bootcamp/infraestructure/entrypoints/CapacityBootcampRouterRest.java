package com.bootcamp.micro.bootcamp.infraestructure.entrypoints;

import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.handler.CapacityBootcampHandlerImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class CapacityBootcampRouterRest {
    
    @Bean
    public RouterFunction<ServerResponse> capacityBootcampRoutes(CapacityBootcampHandlerImpl handler) {
        return RouterFunctions.route()
                .GET("/api/capacity-bootcamps", accept(MediaType.APPLICATION_JSON), handler::getBootcampsWithCapacities)
                .DELETE("/api/capacity-bootcamp/{id}", handler::deleteBootcamp)
                .build();
    }
}