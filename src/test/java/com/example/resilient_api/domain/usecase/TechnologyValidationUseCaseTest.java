package com.example.resilient_api.domain.usecase;

import com.example.resilient_api.domain.enums.TechnicalMessage;
import com.example.resilient_api.domain.exceptions.BusinessException;
import com.example.resilient_api.domain.model.TechnologyValidationResult;
import com.example.resilient_api.domain.spi.TechnologyQueryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TechnologyValidationUseCaseTest {

    private static final List<Long> TECHNOLOGY_IDS = List.of(1L, 2L, 3L);
    private static final String JAVA = "Java";
    private static final String SPRING_BOOT = "Spring Boot";

    @Mock
    private TechnologyQueryPort technologyQueryPort;

    @InjectMocks
    private TechnologyValidationUseCase technologyValidationUseCase;

    @Test
    void debeValidarTecnologiasCuandoLaListaDeIdsEsValida() {
        // Given
        List<TechnologyValidationResult> technologies = List.of(
                new TechnologyValidationResult(1L, JAVA),
                new TechnologyValidationResult(2L, SPRING_BOOT)
        );

        when(technologyQueryPort.findExistingTechnologies(TECHNOLOGY_IDS))
                .thenReturn(Flux.fromIterable(technologies));

        // When
        Mono<List<TechnologyValidationResult>> result = technologyValidationUseCase.validateTechnologies(TECHNOLOGY_IDS);

        // Then
        StepVerifier.create(result)
                .expectNext(technologies)
                .verifyComplete();

        verify(technologyQueryPort).findExistingTechnologies(TECHNOLOGY_IDS);
    }

    @Test
    void debeEliminarTecnologiasDuplicadasCuandoElPuertoRetornaRepetidos() {
        // Given
        List<TechnologyValidationResult> duplicatedTechnologies = List.of(
                new TechnologyValidationResult(1L, JAVA),
                new TechnologyValidationResult(1L, JAVA),
                new TechnologyValidationResult(2L, SPRING_BOOT)
        );

        List<TechnologyValidationResult> expectedTechnologies = List.of(
                new TechnologyValidationResult(1L, JAVA),
                new TechnologyValidationResult(2L, SPRING_BOOT)
        );

        when(technologyQueryPort.findExistingTechnologies(TECHNOLOGY_IDS))
                .thenReturn(Flux.fromIterable(duplicatedTechnologies));

        // When
        Mono<List<TechnologyValidationResult>> result = technologyValidationUseCase.validateTechnologies(TECHNOLOGY_IDS);

        // Then
        StepVerifier.create(result)
                .expectNext(expectedTechnologies)
                .verifyComplete();

        verify(technologyQueryPort).findExistingTechnologies(TECHNOLOGY_IDS);
    }

    @Test
    void debeLanzarBusinessExceptionCuandoLaListaDeIdsEsNula() {
        // Given
        List<Long> technologyIds = null;

        // When
        Mono<List<TechnologyValidationResult>> result = technologyValidationUseCase.validateTechnologies(technologyIds);

        // Then
        StepVerifier.create(result)
                .expectErrorSatisfies(error -> {
                    BusinessException businessException = (BusinessException) error;
                    org.junit.jupiter.api.Assertions.assertEquals(
                            TechnicalMessage.TECHNOLOGY_IDS_REQUIRED,
                            businessException.getTechnicalMessage()
                    );
                })
                .verify();
    }

    @Test
    void debeLanzarBusinessExceptionCuandoLaListaDeIdsEstaVacia() {
        // Given
        List<Long> technologyIds = List.of();

        // When
        Mono<List<TechnologyValidationResult>> result = technologyValidationUseCase.validateTechnologies(technologyIds);

        // Then
        StepVerifier.create(result)
                .expectErrorSatisfies(error -> {
                    BusinessException businessException = (BusinessException) error;
                    org.junit.jupiter.api.Assertions.assertEquals(
                            TechnicalMessage.TECHNOLOGY_IDS_REQUIRED,
                            businessException.getTechnicalMessage()
                    );
                })
                .verify();
    }
}