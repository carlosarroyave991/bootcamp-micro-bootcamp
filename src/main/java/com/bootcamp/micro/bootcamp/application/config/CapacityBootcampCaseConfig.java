package com.bootcamp.micro.bootcamp.application.config;

import com.bootcamp.micro.bootcamp.domain.ports.api.CapacityBootcampServicePort;
import com.bootcamp.micro.bootcamp.domain.ports.spi.BootcampPersistencePort;
import com.bootcamp.micro.bootcamp.domain.ports.spi.CapacityPersistencePort;
import com.bootcamp.micro.bootcamp.domain.usecase.CapacityBootcampUseCase;
import com.bootcamp.micro.bootcamp.infraestructure.adapters.webclient.CapacityBootcampServiceAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuración de Spring para la inyección de dependencias de CapacityBootcamp.
 * 
 * Esta clase maneja la lógica combinada que obtiene datos del microservicio
 * de capacity y los enriquece con información local del bootcamp.
 */
@Configuration
@RequiredArgsConstructor
public class CapacityBootcampCaseConfig {
    
    /** WebClient para comunicación con microservicio de capacity */
    private final WebClient webClient;
    
    /**
     * Crea el adaptador para obtener datos combinados del microservicio capacity.
     * 
     * @return Implementación del puerto de persistencia para CapacityBootcamp
     */
    @Bean
    public CapacityPersistencePort capacityBootcampWebClientAdapter(){
        return new CapacityBootcampServiceAdapter(webClient);
    }
    
    /**
     * Crea el caso de uso para lógica combinada CapacityBootcamp.
     * 
     * @param capacityPersistencePort Puerto para datos del microservicio capacity
     * @param bootcampPersistencePort Puerto para datos locales de bootcamp
     * @return Implementación del puerto de servicio CapacityBootcamp
     */
    @Bean
    public CapacityBootcampServicePort capacityBootcampServicePort(
            CapacityPersistencePort capacityPersistencePort,
            BootcampPersistencePort bootcampPersistencePort){
        return new CapacityBootcampUseCase(capacityPersistencePort, bootcampPersistencePort);
    }
}