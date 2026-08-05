package com.example.resilient_api.domain.api;

import reactor.core.publisher.Mono;

import java.util.List;

public interface TechnologyEliminationPort {
    Mono<Void> execute(List<Long> ids);
}
