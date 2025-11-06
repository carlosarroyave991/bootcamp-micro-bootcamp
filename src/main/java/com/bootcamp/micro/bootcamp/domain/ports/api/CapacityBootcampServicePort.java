package com.bootcamp.micro.bootcamp.domain.ports.api;

import com.bootcamp.micro.bootcamp.domain.model.CapacityBootcampModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CapacityBootcampServicePort {
    Flux<CapacityBootcampModel> getBootcampsWithCapacities();
    Flux<CapacityBootcampModel> getBootcampsWithCapacities(String sortBy, String sortDirection);
    Mono<Void> deleteBootcamp(Long bootcampId);
}