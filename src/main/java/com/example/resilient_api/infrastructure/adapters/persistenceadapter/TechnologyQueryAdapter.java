package com.example.resilient_api.infrastructure.adapters.persistenceadapter;

import com.example.resilient_api.domain.model.TechnologyValidationResult;
import com.example.resilient_api.domain.spi.TechnologyQueryPort;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.entity.TechnologyEntity;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.repository.TechnologyRepository;
import lombok.AllArgsConstructor;
import reactor.core.publisher.Flux;

import java.util.List;

@AllArgsConstructor
public class TechnologyQueryAdapter implements TechnologyQueryPort {
    private final TechnologyRepository technologyRepository;

    @Override
    public Flux<TechnologyValidationResult> findExistingTechnologies(List<Long> technologyIds) {
        return technologyRepository.findExistingTechnologies(technologyIds)
                .map(TechnologyQueryAdapter::toValidationResult);
    }

    private static TechnologyValidationResult toValidationResult(TechnologyEntity entity) {
        return new TechnologyValidationResult(entity.getId(), entity.getName());
    }
}