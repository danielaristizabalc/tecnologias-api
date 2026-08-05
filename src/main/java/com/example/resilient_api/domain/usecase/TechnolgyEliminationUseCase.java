package com.example.resilient_api.domain.usecase;

import com.example.resilient_api.domain.api.TechnologyEliminationPort;
import com.example.resilient_api.domain.enums.TechnicalMessage;
import com.example.resilient_api.domain.exceptions.BusinessException;
import com.example.resilient_api.domain.spi.TechnologyPersistencePort;
import reactor.core.publisher.Mono;

import java.util.List;


public class TechnolgyEliminationUseCase implements TechnologyEliminationPort {

    private final TechnologyPersistencePort technologyPersistencePort;

    public TechnolgyEliminationUseCase(TechnologyPersistencePort technologyPersistencePort) {
        this.technologyPersistencePort = technologyPersistencePort;
    }

    @Override
    public Mono<Void> execute(List<Long> ids) {
        return technologyPersistencePort.deleteByIds(ids)
                .onErrorMap(error -> new BusinessException(TechnicalMessage.TECHNOLGY_ELIMINATION));
    }
}
