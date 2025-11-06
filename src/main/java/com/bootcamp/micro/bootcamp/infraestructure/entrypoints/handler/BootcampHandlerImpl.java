package com.bootcamp.micro.bootcamp.infraestructure.entrypoints.handler;

import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import com.bootcamp.micro.bootcamp.domain.ports.api.BootcampServicePort;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.request.AssociateCapacitiesRequest;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.request.BootcampRequestDto;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.mapper.BootcampDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class BootcampHandlerImpl {
    
    private final BootcampServicePort bootcampServicePort;
    private final BootcampDtoMapper mapper;
    
    public Mono<ServerResponse> registerBootcamp(ServerRequest request) {
        return request.bodyToMono(BootcampRequestDto.class)
                .map(mapper::toModel)
                .flatMap(bootcampServicePort::registerBootcamp)
                .cast(BootcampModel.class)
                .map(mapper::toResponseDto)
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }
    
    public Mono<ServerResponse> associateBootcamps(ServerRequest request) {
        Long bootcampId = Long.valueOf(request.pathVariable("id"));
        return request.bodyToMono(AssociateCapacitiesRequest.class)
                .flatMap(req -> bootcampServicePort.associateBootcamps(bootcampId, req.getCapacityIds()))
                .then(ServerResponse.ok().build());
    }
    
    public Mono<ServerResponse> getCapacitiesByBootcamp(ServerRequest request) {
        Long bootcampId = Long.valueOf(request.pathVariable("id"));
        return bootcampServicePort.getCapacitiesByBootcamp(bootcampId)
                .map(mapper::toResponseDto)
                .collectList()
                .flatMap(capacities -> ServerResponse.ok().bodyValue(capacities));
    }

}