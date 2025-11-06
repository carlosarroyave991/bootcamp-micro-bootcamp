package com.bootcamp.micro.bootcamp.domain.usecase;

import com.bootcamp.micro.bootcamp.domain.exception.DuplicateResourceException;
import com.bootcamp.micro.bootcamp.domain.exception.NotFoundException;
import com.bootcamp.micro.bootcamp.domain.exception.ValidationException;
import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import com.bootcamp.micro.bootcamp.domain.ports.api.BootcampServicePort;
import com.bootcamp.micro.bootcamp.domain.ports.spi.BootcampPersistencePort;
import com.bootcamp.micro.bootcamp.domain.ports.spi.CapacityPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.HashSet;
import java.util.List;

import static com.bootcamp.micro.bootcamp.domain.exception.error.CommonErrorCode.*;

@RequiredArgsConstructor
public class BootcampUseCase implements BootcampServicePort {
    private final BootcampPersistencePort bootcampPersistencePort;
    private final CapacityPersistencePort capacityPersistencePort;

    @Override
    @Transactional
    public Mono<Object> registerBootcamp(BootcampModel model) {
        return bootcampPersistencePort.findByName(model.getName())
                .flatMap(existingBootcamp ->
                        Mono.error(new DuplicateResourceException(RESOURCE_ALREADY_EXISTS))
                        )
                .switchIfEmpty(Mono.defer(() -> bootcampPersistencePort.save(model)));
    }

    @Override
    public Mono<Void> associateBootcamps(Long bootcampId, List<Long> capacityIds) {
        return validateCapacityAssociation(capacityIds)
                .then(bootcampPersistencePort.existsById(bootcampId)
                        .flatMap(exists -> exists ? 
                                Mono.just(exists) : 
                                Mono.error(new NotFoundException(RESOURCE_NOT_FOUND)))
                        .then(capacityPersistencePort.associateCapacitiesToBootcamp(bootcampId, capacityIds)));
    }

    @Override
    public Flux<BootcampModel> getCapacitiesByBootcamp(Long bootcampId) {
        return capacityPersistencePort.getCapacitiesByBootcamp(bootcampId);
    }

    private Mono<Void> validateCapacityAssociation(List<Long> capacityIds) {
        if (capacityIds.isEmpty()) {
            return Mono.error(new ValidationException(INSUFFICIENT_CAPACITIES));
        }
        if (capacityIds.size() > 4) {
            return Mono.error(new ValidationException(EXCESSIVE_CAPACITIES));
        }
        if (new HashSet<>(capacityIds).size() != capacityIds.size()) {
            return Mono.error(new ValidationException(DUPLICATE_CAPACITIES));
        }
        return Mono.empty();
    }
}
