package com.bootcamp.micro.bootcamp.domain.ports.spi;

import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import reactor.core.publisher.Mono;

public interface BootcampPersistencePort {
    Mono<BootcampModel>save(BootcampModel model);
    Mono<BootcampModel>findById(Long id);
    Mono<Boolean>existsById(Long id);
    Mono<BootcampModel>findByName(String name);
    Mono<Void> delete(Long bootcampId);
}
