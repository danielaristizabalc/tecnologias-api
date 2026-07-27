package com.example.resilient_api.domain.spi;

import reactor.core.publisher.Flux;

import java.util.List;

public interface TechnologyQueryPort {
    Flux<Long> findExistingIds(List<Long> technologyIds);
}