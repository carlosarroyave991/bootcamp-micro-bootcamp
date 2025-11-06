package com.bootcamp.micro.bootcamp.domain.ports.spi;

import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import com.bootcamp.micro.bootcamp.domain.model.CapacityDetailModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacityPersistencePort {
    Mono<Void> associateCapacitiesToBootcamp(Long bootcampId, List<Long>capacityIds);
    Flux<BootcampModel> getCapacitiesByBootcamp(Long bootcampId);
    Flux<CapacityDetailModel> getBootcampsWithCapacitiesFromCapacityService();
}
