package com.bootcamp.micro.bootcamp.domain.ports.api;

import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface BootcampServicePort {
    Mono<Object> registerBootcamp(BootcampModel model);
    Mono<Void> associateBootcamps(Long bootcampId, List<Long> capacityIds);
    Flux<BootcampModel> getCapacitiesByBootcamp(Long bootcampId);
}
