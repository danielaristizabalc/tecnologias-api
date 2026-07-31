package com.example.resilient_api.infrastructure.adapters.persistenceadapter;

import com.example.resilient_api.domain.model.TechnologyValidationResult;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.entity.TechnologyEntity;
import com.example.resilient_api.infrastructure.adapters.persistenceadapter.repository.TechnologyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TechnologyQueryAdapterTest {

    private static final List<Long> TECHNOLOGY_IDS = List.of(1L, 2L, 3L);
    private static final String JAVA = "Java";
    private static final String SPRING_BOOT = "Spring Boot";

    @Mock
    private TechnologyRepository technologyRepository;

    @InjectMocks
    private TechnologyQueryAdapter technologyQueryAdapter;

    @Test
    void debeRetornarLasTecnologiasExistentesCuandoElRepositorioEncuentraCoincidencias() {
        // Given
        TechnologyEntity javaEntity = new TechnologyEntity();
        javaEntity.setId(1L);
        javaEntity.setName(JAVA);

        TechnologyEntity springBootEntity = new TechnologyEntity();
        springBootEntity.setId(2L);
        springBootEntity.setName(SPRING_BOOT);

        when(technologyRepository.findExistingTechnologies(TECHNOLOGY_IDS))
                .thenReturn(Flux.just(javaEntity, springBootEntity));

        // When
        Flux<TechnologyValidationResult> result = technologyQueryAdapter.findExistingTechnologies(TECHNOLOGY_IDS);

        // Then
        StepVerifier.create(result)
                .expectNext(new TechnologyValidationResult(1L, JAVA))
                .expectNext(new TechnologyValidationResult(2L, SPRING_BOOT))
                .verifyComplete();

        verify(technologyRepository).findExistingTechnologies(TECHNOLOGY_IDS);
    }

    @Test
    void debeRetornarUnFluxVacioCuandoElRepositorioNoEncuentraTecnologias() {
        // Given
        when(technologyRepository.findExistingTechnologies(TECHNOLOGY_IDS)).thenReturn(Flux.empty());

        // When
        Flux<TechnologyValidationResult> result = technologyQueryAdapter.findExistingTechnologies(TECHNOLOGY_IDS);

        // Then
        StepVerifier.create(result)
                .verifyComplete();

        verify(technologyRepository).findExistingTechnologies(TECHNOLOGY_IDS);
    }
}