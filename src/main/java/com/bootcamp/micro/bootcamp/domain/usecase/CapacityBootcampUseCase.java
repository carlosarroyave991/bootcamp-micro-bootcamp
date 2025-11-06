package com.bootcamp.micro.bootcamp.domain.usecase;

import com.bootcamp.micro.bootcamp.domain.exception.NotFoundException;
import com.bootcamp.micro.bootcamp.domain.model.CapacityBootcampModel;
import com.bootcamp.micro.bootcamp.domain.ports.api.CapacityBootcampServicePort;
import com.bootcamp.micro.bootcamp.domain.ports.spi.BootcampPersistencePort;
import com.bootcamp.micro.bootcamp.domain.ports.spi.CapacityPersistencePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static com.bootcamp.micro.bootcamp.domain.exception.error.CommonErrorCode.ID_NOT_FOUND;

@RequiredArgsConstructor
public class CapacityBootcampUseCase implements CapacityBootcampServicePort {
    private final CapacityPersistencePort capacityPersistencePort;
    private final BootcampPersistencePort bootcampPersistencePort;
    
    @Override
    public Flux<CapacityBootcampModel> getBootcampsWithCapacities() {
        return capacityPersistencePort.getBootcampsWithCapacitiesFromCapacityService()
                .groupBy(capacity -> capacity.getBootcampId())
                .flatMap(group -> 
                    bootcampPersistencePort.findById(group.key())
                            .zipWith(group.collectList())
                            .map(tuple -> {
                                var bootcamp = tuple.getT1();
                                var capacities = tuple.getT2();
                                return new CapacityBootcampModel(
                                    bootcamp.getId(),
                                    bootcamp.getName(),
                                    bootcamp.getDescription(),
                                    bootcamp.getReleaseDate(),
                                    bootcamp.getCourseDuration(),
                                    capacities
                                );
                            })
                );
    }

    public Flux<CapacityBootcampModel> getBootcampsWithCapacities(String sortBy, String sortDirection) {
        return getBootcampsWithCapacities()
                .sort((b1, b2) -> {
                    int comparison = 0;
                    if ("name".equals(sortBy)) {
                        comparison = b1.getBootcampName().compareTo(b2.getBootcampName());
                    } else if ("capacities".equals(sortBy)) {
                        comparison = Integer.compare(b1.getCapacities().size(), b2.getCapacities().size());
                    }
                    return "desc".equals(sortDirection) ? -comparison : comparison;
                });
    }

    @Override
    public Mono<Void> deleteBootcamp(Long bootcampId) {
        return bootcampPersistencePort.findById(bootcampId)
                .switchIfEmpty(Mono.error(new NotFoundException(ID_NOT_FOUND)))
                .flatMap(existing -> bootcampPersistencePort.delete(bootcampId));
    }
}
