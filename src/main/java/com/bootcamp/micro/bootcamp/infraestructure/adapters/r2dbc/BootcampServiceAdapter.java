package com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc;

import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import com.bootcamp.micro.bootcamp.domain.ports.spi.BootcampPersistencePort;
import com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.mapper.BootcampEntityMapper;
import com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.repository.BootcampRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class BootcampServiceAdapter implements BootcampPersistencePort {
    private final BootcampRepository repository;
    private final BootcampEntityMapper mapper;

    @Override
    public Mono<BootcampModel> save(BootcampModel model) {
        return repository.save(mapper.toEntity(model))
                .map(mapper::toModel);
    }

    @Override
    public Mono<BootcampModel> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toModel);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public Mono<BootcampModel> findByName(String name) {
        return repository.findByName(name)
                .map(mapper::toModel);
    }

    @Override
    public Mono<Void> delete(Long bootcampId) {
        return repository.deleteById(bootcampId);
    }
}
