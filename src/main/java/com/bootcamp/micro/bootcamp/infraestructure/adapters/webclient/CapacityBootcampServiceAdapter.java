package com.bootcamp.micro.bootcamp.infraestructure.adapters.webclient;

import com.bootcamp.micro.bootcamp.domain.exception.ValidationException;
import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import com.bootcamp.micro.bootcamp.domain.model.CapacityDetailModel;
import com.bootcamp.micro.bootcamp.domain.ports.spi.CapacityPersistencePort;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.request.AssociateCapacitiesRequest;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.response.CapacityBootcampResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

import static com.bootcamp.micro.bootcamp.domain.exception.error.CommonErrorCode.INVALID_ID;

@RequiredArgsConstructor
public class CapacityBootcampServiceAdapter implements CapacityPersistencePort {
    private final WebClient webClient;
    
    @Override
    public Mono<Void> associateCapacitiesToBootcamp(Long bootcampId, List<Long> capacityIds) {
        AssociateCapacitiesRequest request = new AssociateCapacitiesRequest(bootcampId, capacityIds);
        
        return webClient.post()
                .uri("/api/capacities/associate")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Void.class)
                .onErrorMap(WebClientResponseException.class, this::mapWebClientError);
    }
    
    @Override
    public Flux<BootcampModel> getCapacitiesByBootcamp(Long bootcampId) {
        return webClient.get()
                .uri("/api/capacities/bootcamp/{bootcampId}", bootcampId)
                .retrieve()
                .bodyToFlux(BootcampModel.class);
    }

    private Throwable mapWebClientError(WebClientResponseException ex) {
        if (ex.getStatusCode() == HttpStatus.BAD_REQUEST) {
            // El microservicio capacity devolvió 400 - Invalid identifier
            return new ValidationException(INVALID_ID);
        }
        // Para otros errores, mantener el original
        return ex;
    }

    @Override
    public Flux<CapacityDetailModel> getBootcampsWithCapacitiesFromCapacityService() {
        return webClient.get()
                .uri("/api/capacities/all")
                .retrieve()
                .bodyToFlux(CapacityBootcampResponse.class)
                .flatMap(response ->
                        Flux.fromIterable(response.getCapacities())
                                .map(capacity -> {
                                    capacity.setBootcampId(response.getBootcampId());
                                    return capacity;
                                })
                );
    }
}
