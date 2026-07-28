package com.example.resilient_api.domain.spi;

import com.example.resilient_api.domain.model.TechnologyValidationResult;
import reactor.core.publisher.Flux;

import java.util.List;

public interface TechnologyQueryPort {
    Flux<TechnologyValidationResult> findExistingTechnologies(List<Long> technologyIds);
}