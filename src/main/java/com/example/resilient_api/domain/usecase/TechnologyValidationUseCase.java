package com.example.resilient_api.domain.usecase;

import com.example.resilient_api.domain.api.TechnologyValidationServicePort;
import com.example.resilient_api.domain.enums.TechnicalMessage;
import com.example.resilient_api.domain.exceptions.BusinessException;
import com.example.resilient_api.domain.spi.TechnologyQueryPort;
import reactor.core.publisher.Mono;

import java.util.List;

public class TechnologyValidationUseCase implements TechnologyValidationServicePort {

    private final TechnologyQueryPort technologyQueryPort;

    public TechnologyValidationUseCase(TechnologyQueryPort technologyQueryPort) {
        this.technologyQueryPort = technologyQueryPort;
    }

    @Override
    public Mono<List<Long>> validateTechnologies(List<Long> technologyIds) {
        if (technologyIds == null || technologyIds.isEmpty()) {
            return Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_IDS_REQUIRED));
        }

        return technologyQueryPort.findExistingIds(technologyIds)
                .distinct()
                .collectList();
    }
}