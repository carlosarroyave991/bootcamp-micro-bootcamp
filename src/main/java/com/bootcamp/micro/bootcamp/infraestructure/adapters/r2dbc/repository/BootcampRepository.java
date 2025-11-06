package com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.repository;

import com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.entity.BootcampEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BootcampRepository extends ReactiveCrudRepository<BootcampEntity, Long> {
    Mono<BootcampEntity>findByName(String name);
    Flux<BootcampEntity>findAllBy(Pageable pageable);
}
