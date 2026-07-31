package com.example.resilient_api.infrastructure.adapters.persistenceadapter;

import com.example.resilient_api.domain.model.Technology;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.entity.TechnologyEntity;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.mapper.TechnologyEntityMapper;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.repository.TechnologyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SaveTechnologyAdapterTest {

    private static final String TECHNOLOGY_NAME = "Java";
    private static final String TECHNOLOGY_DESCRIPTION = "Backend language";

    @Mock
    private TechnologyRepository technologyRepository;

    @Mock
    private TechnologyEntityMapper technologyEntityMapper;

    @InjectMocks
    private SaveTechnologyAdapter saveTechnologyAdapter;

    @Test
    void debeGuardarTecnologiaCuandoRecibeUnModeloValido() {
        // Given
        Technology technology = new Technology(null, TECHNOLOGY_NAME, TECHNOLOGY_DESCRIPTION);
        TechnologyEntity technologyEntity = new TechnologyEntity();
        technologyEntity.setName(TECHNOLOGY_NAME);
        technologyEntity.setDescription(TECHNOLOGY_DESCRIPTION);

        TechnologyEntity savedEntity = new TechnologyEntity();
        savedEntity.setId(1L);
        savedEntity.setName(TECHNOLOGY_NAME);
        savedEntity.setDescription(TECHNOLOGY_DESCRIPTION);

        Technology savedTechnology = new Technology(1L, TECHNOLOGY_NAME, TECHNOLOGY_DESCRIPTION);

        when(technologyEntityMapper.toEntity(technology)).thenReturn(technologyEntity);
        when(technologyRepository.save(technologyEntity)).thenReturn(Mono.just(savedEntity));
        when(technologyEntityMapper.toModel(savedEntity)).thenReturn(savedTechnology);

        // When
        Mono<Technology> result = saveTechnologyAdapter.save(technology);

        // Then
        StepVerifier.create(result)
                .expectNext(savedTechnology)
                .verifyComplete();

        verify(technologyEntityMapper).toEntity(technology);
        verify(technologyRepository).save(technologyEntity);
        verify(technologyEntityMapper).toModel(savedEntity);
    }

    @Test
    void debeRetornarTrueCuandoExisteTecnologiaPorNombre() {
        // Given
        TechnologyEntity technologyEntity = new TechnologyEntity();
        technologyEntity.setId(1L);
        technologyEntity.setName(TECHNOLOGY_NAME);
        technologyEntity.setDescription(TECHNOLOGY_DESCRIPTION);

        Technology technology = new Technology(1L, TECHNOLOGY_NAME, TECHNOLOGY_DESCRIPTION);

        when(technologyRepository.findByName(TECHNOLOGY_NAME)).thenReturn(Mono.just(technologyEntity));
        when(technologyEntityMapper.toModel(technologyEntity)).thenReturn(technology);

        // When
        Mono<Boolean> result = saveTechnologyAdapter.existByName(TECHNOLOGY_NAME);

        // Then
        StepVerifier.create(result)
                .expectNext(true)
                .verifyComplete();

        verify(technologyRepository).findByName(TECHNOLOGY_NAME);
        verify(technologyEntityMapper).toModel(technologyEntity);
    }

    @Test
    void debeRetornarFalseCuandoNoExisteTecnologiaPorNombre() {
        // Given
        when(technologyRepository.findByName(TECHNOLOGY_NAME)).thenReturn(Mono.empty());

        // When
        Mono<Boolean> result = saveTechnologyAdapter.existByName(TECHNOLOGY_NAME);

        // Then
        StepVerifier.create(result)
                .expectNext(false)
                .verifyComplete();

        verify(technologyRepository).findByName(TECHNOLOGY_NAME);
    }
}