package com.bootcamp.micro.bootcamp.application.config;

import com.bootcamp.micro.bootcamp.domain.ports.api.BootcampServicePort;
import com.bootcamp.micro.bootcamp.domain.ports.spi.BootcampPersistencePort;
import com.bootcamp.micro.bootcamp.domain.ports.spi.CapacityPersistencePort;
import com.bootcamp.micro.bootcamp.domain.usecase.BootcampUseCase;
import com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.BootcampServiceAdapter;
import com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.mapper.BootcampEntityMapper;
import com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.repository.BootcampRepository;
import com.bootcamp.micro.bootcamp.infraestructure.adapters.webclient.CapacityBootcampServiceAdapter;
import org.springframework.web.reactive.function.client.WebClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de Spring para la inyección de dependencias de Bootcamp.
 * 
 * Esta clase implementa el patrón de Arquitectura Hexagonal (Ports & Adapters)
 * configurando las dependencias entre las capas:
 * - Domain (casos de uso y puertos)
 * - Infrastructure (adaptadores y repositorios)
 * 
 * El flujo de dependencias es:
 * Controller -> ServicePort -> UseCase -> PersistencePort -> Adapter -> Repository
 */
@Configuration
@RequiredArgsConstructor
public class BootcampCaseConfig {
    
    /** Repository de Spring Data R2DBC inyectado automáticamente */
    private final BootcampRepository repository;
    
    /** Mapper para convertir entre entidades y modelos de dominio */
    private final BootcampEntityMapper entityMapper;
    
    /** WebClient para comunicación con microservicio de capacity */
    private final WebClient webClient;
    
    /**
     * Crea el adaptador de persistencia que implementa el puerto de salida.
     * 
     * Este bean actúa como puente entre el dominio y la infraestructura,
     * convirtiendo las operaciones del dominio en operaciones de base de datos.
     * 
     * @return Implementación del puerto de persistencia
     */
    @Bean
    public BootcampPersistencePort bootcampPersistencePort(){
        return new BootcampServiceAdapter(repository, entityMapper);
    }
    
    /**
     * Crea el adaptador de WebClient para comunicación con microservicio capacity.
     * 
     * @return Implementación del puerto de persistencia para capacity
     */
    @Bean
    public CapacityPersistencePort capacityPersistencePort(){
        return new CapacityBootcampServiceAdapter(webClient);
    }
    
    /**
     * Crea el caso de uso que implementa el puerto de entrada.
     * 
     * Este bean contiene la lógica de negocio y orquesta las operaciones
     * del dominio utilizando el puerto de persistencia.
     * 
     * @param bootcampPersistencePort Puerto de salida para operaciones de persistencia
     * @param capacityPersistencePort Puerto de salida para comunicación con microservicio capacity
     * @return Implementación del puerto de servicio (caso de uso)
     */
    @Bean
    public BootcampServicePort bootcampServicePort(BootcampPersistencePort bootcampPersistencePort, CapacityPersistencePort capacityPersistencePort){
        return new BootcampUseCase(bootcampPersistencePort, capacityPersistencePort);
    }
}
