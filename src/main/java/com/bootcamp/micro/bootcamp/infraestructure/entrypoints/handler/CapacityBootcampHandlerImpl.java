package com.bootcamp.micro.bootcamp.infraestructure.entrypoints.handler;

import com.bootcamp.micro.bootcamp.domain.ports.api.CapacityBootcampServicePort;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.mapper.CapacityBootcampDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class CapacityBootcampHandlerImpl {
    
    private final CapacityBootcampServicePort capacityBootcampServicePort;
    private final CapacityBootcampDtoMapper mapper;
    
    public Mono<ServerResponse> getBootcampsWithCapacities(ServerRequest request) {
        String sortBy = request.queryParam("sortBy").orElse("name");
        String sortDirection = request.queryParam("sortDirection").orElse("asc");
        
        return capacityBootcampServicePort.getBootcampsWithCapacities(sortBy, sortDirection)
                .map(mapper::toResponseDto)
                .collectList()
                .flatMap(bootcamps -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(bootcamps));
    }
    
    public Mono<ServerResponse> deleteBootcamp(ServerRequest request) {
        Long bootcampId = Long.valueOf(request.pathVariable("id"));
        return capacityBootcampServicePort.deleteBootcamp(bootcampId)
                .then(ServerResponse.noContent().build());
    }
    

}