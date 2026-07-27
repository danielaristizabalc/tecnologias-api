package com.example.resilient_api.domain.api;

import reactor.core.publisher.Mono;

import java.util.List;

public interface TechnologyValidationServicePort {
    Mono<List<Long>> validateTechnologies(List<Long> technologyIds);
}