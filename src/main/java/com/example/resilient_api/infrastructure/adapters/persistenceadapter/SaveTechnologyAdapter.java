package com.example.resilient_api.infrastructure.adapters.persistenceadapter;

import com.example.resilient_api.domain.enums.TechnicalMessage;
import com.example.resilient_api.domain.exceptions.BusinessException;
import com.example.resilient_api.domain.model.Technology;
import com.example.resilient_api.domain.spi.TechnologyPersistencePort;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.mapper.TechnologyEntityMapper;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.repository.TechnologyRepository;
import lombok.AllArgsConstructor;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Mono;

import java.util.List;

@AllArgsConstructor
public class SaveTechnologyAdapter implements TechnologyPersistencePort {
    private final TechnologyRepository technologyRepository;
    private final TechnologyEntityMapper technologyEntityMapper;
    private final TransactionalOperator operator;

    @Override
    public Mono<Technology> save(Technology technology) {
        return technologyRepository.save(technologyEntityMapper.toEntity(technology))
                .map(technologyEntityMapper::toModel);
    }

    @Override
    public Mono<Boolean> existByName(String name) {
        return technologyRepository.findByName(name)
                .map(technologyEntityMapper::toModel)
                .map(technology -> true)
                .defaultIfEmpty(false);
    }

    @Override
    public Mono<Void> deleteByIds(List<Long> ids) {
        return technologyRepository.findAllById(ids)
                .collectList()
                .flatMap(foundTechnologies -> {
                    if (foundTechnologies.size() != ids.size()) {
                        return Mono.error(new BusinessException(TechnicalMessage.TECHNOLGY_ELIMINATION_IDS));
                    }
                    return technologyRepository.deleteAll(foundTechnologies);
                })
                .as(operator::transactional)
                .then();
    }
}