package com.example.resilient_api.infrastructure.adapters.persistenceadapter;

import com.example.resilient_api.domain.spi.TechnologyQueryPort;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.repository.TechnologyRepository;
import lombok.AllArgsConstructor;
import reactor.core.publisher.Flux;

import java.util.List;

@AllArgsConstructor
public class TechnologyQueryAdapter implements TechnologyQueryPort {
    private final TechnologyRepository technologyRepository;

    @Override
    public Flux<Long> findExistingIds(List<Long> technologyIds) {
        return technologyRepository.findExistingIds(technologyIds);
    }
}