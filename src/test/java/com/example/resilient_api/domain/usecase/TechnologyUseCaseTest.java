package com.example.resilient_api.domain.usecase;

import com.example.resilient_api.domain.enums.TechnicalMessage;
import com.example.resilient_api.domain.exceptions.BusinessException;
import com.example.resilient_api.domain.model.Technology;
import com.example.resilient_api.domain.spi.TechnologyPersistencePort;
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
class TechnologyUseCaseTest {

    private static final String TECHNOLOGY_NAME = "Java";
    private static final String TECHNOLOGY_DESCRIPTION = "Backend language";

    @Mock
    private TechnologyPersistencePort technologyPersistencePort;

    @InjectMocks
    private TechnologyUseCase technologyUseCase;

    @Test
    void debeRegistrarTecnologiaCuandoNoExistePreviamente() {
        // Given
        Technology technology = new Technology(null, TECHNOLOGY_NAME, TECHNOLOGY_DESCRIPTION);

        Technology savedTechnology = new Technology(1L, TECHNOLOGY_NAME, TECHNOLOGY_DESCRIPTION);

        when(technologyPersistencePort.existByName(TECHNOLOGY_NAME)).thenReturn(Mono.just(false));
        when(technologyPersistencePort.save(technology)).thenReturn(Mono.just(savedTechnology));

        // When
        Mono<Technology> result = technologyUseCase.registerTechnology(technology);

        // Then
        StepVerifier.create(result)
                .expectNext(savedTechnology)
                .verifyComplete();

        verify(technologyPersistencePort).existByName(TECHNOLOGY_NAME);
        verify(technologyPersistencePort).save(technology);
    }

    @Test
    void debeLanzarBusinessExceptionCuandoLaTecnologiaYaExiste() {
        // Given
        Technology technology = new Technology(null, TECHNOLOGY_NAME, TECHNOLOGY_DESCRIPTION);

        when(technologyPersistencePort.existByName(TECHNOLOGY_NAME)).thenReturn(Mono.just(true));

        // When
        Mono<Technology> result = technologyUseCase.registerTechnology(technology);

        // Then
        StepVerifier.create(result)
                .expectErrorSatisfies(error -> {
                    BusinessException businessException = (BusinessException) error;
                    org.junit.jupiter.api.Assertions.assertEquals(
                            TechnicalMessage.TECHNOLOGY_ALREADY_EXISTS,
                            businessException.getTechnicalMessage()
                    );
                })
                .verify();

        verify(technologyPersistencePort).existByName(TECHNOLOGY_NAME);
    }

    @Test
    void debeLanzarBusinessExceptionCuandoLaTecnologiaEsNula() {
        // Given
        Technology technology = null;

        // When
        Mono<Technology> result = technologyUseCase.registerTechnology(technology);

        // Then
        StepVerifier.create(result)
                .expectErrorSatisfies(error -> {
                    BusinessException businessException = (BusinessException) error;
                    org.junit.jupiter.api.Assertions.assertEquals(
                            TechnicalMessage.TECHNOLOGY_NAME_REQUIRED,
                            businessException.getTechnicalMessage()
                    );
                })
                .verify();
    }

    @Test
    void debeLanzarBusinessExceptionCuandoElNombreEsInvalido() {
        // Given
        Technology technology = new Technology(null, "   ", TECHNOLOGY_DESCRIPTION);

        // When
        Mono<Technology> result = technologyUseCase.registerTechnology(technology);

        // Then
        StepVerifier.create(result)
                .expectErrorSatisfies(error -> {
                    BusinessException businessException = (BusinessException) error;
                    org.junit.jupiter.api.Assertions.assertEquals(
                            TechnicalMessage.TECHNOLOGY_NAME_REQUIRED,
                            businessException.getTechnicalMessage()
                    );
                })
                .verify();
    }

    @Test
    void debeLanzarBusinessExceptionCuandoLaDescripcionEsInvalida() {
        // Given
        Technology technology = new Technology(null, TECHNOLOGY_NAME, "   ");

        // When
        Mono<Technology> result = technologyUseCase.registerTechnology(technology);

        // Then
        StepVerifier.create(result)
                .expectErrorSatisfies(error -> {
                    BusinessException businessException = (BusinessException) error;
                    org.junit.jupiter.api.Assertions.assertEquals(
                            TechnicalMessage.TECHNOLOGY_DESCRIPTION_REQUIRED,
                            businessException.getTechnicalMessage()
                    );
                })
                .verify();
    }

    @Test
    void debeLanzarBusinessExceptionCuandoElNombreSuperaElMaximoPermitido() {
        // Given
        Technology technology = new Technology(null, "A".repeat(51), TECHNOLOGY_DESCRIPTION);

        // When
        Mono<Technology> result = technologyUseCase.registerTechnology(technology);

        // Then
        StepVerifier.create(result)
                .expectErrorSatisfies(error -> {
                    BusinessException businessException = (BusinessException) error;
                    org.junit.jupiter.api.Assertions.assertEquals(
                            TechnicalMessage.TECHNOLOGY_NAME_MAX_LENGTH,
                            businessException.getTechnicalMessage()
                    );
                })
                .verify();
    }

    @Test
    void debeLanzarBusinessExceptionCuandoLaDescripcionSuperaElMaximoPermitido() {
        // Given
        Technology technology = new Technology(null, TECHNOLOGY_NAME, "A".repeat(91));

        // When
        Mono<Technology> result = technologyUseCase.registerTechnology(technology);

        // Then
        StepVerifier.create(result)
                .expectErrorSatisfies(error -> {
                    BusinessException businessException = (BusinessException) error;
                    org.junit.jupiter.api.Assertions.assertEquals(
                            TechnicalMessage.TECHNOLOGY_DESCRIPTION_MAX_LENGTH,
                            businessException.getTechnicalMessage()
                    );
                })
                .verify();
    }
}