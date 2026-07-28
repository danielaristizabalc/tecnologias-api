package com.example.resilient_api.domain.api;

import com.example.resilient_api.domain.model.TechnologyValidationResult;
import reactor.core.publisher.Mono;

import java.util.List;

public interface TechnologyValidationServicePort {
    Mono<List<TechnologyValidationResult>> validateTechnologies(List<Long> technologyIds);
}