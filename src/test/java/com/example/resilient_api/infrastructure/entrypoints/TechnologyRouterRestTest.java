package com.example.resilient_api.infrastructure.entrypoints;

import com.example.resilient_api.infrastructure.entrypoints.handler.TechnologyHandlerImpl;
import com.example.resilient_api.infrastructure.entrypoints.handler.TechnologyValidationHandlerImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TechnologyRouterRestTest {

    @Mock
    private TechnologyHandlerImpl technologyHandler;

    @Mock
    private TechnologyValidationHandlerImpl technologyValidationHandler;

    @InjectMocks
    private TechnologyRouterRest technologyRouterRest;

    @Test
        void debeEnrutarPostTechnologyCuandoSeInvocaLaRutaDeCreacion() {
        // Given
        when(technologyHandler.createTechnology(any(ServerRequest.class)))
                .thenReturn(ServerResponse.status(HttpStatus.CREATED).bodyValue("technology-created"));

        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                technologyRouterRest.technologyRouterFunction(technologyHandler)
        ).build();

        // When / Then
        webTestClient.post()
                .uri("/technology")
                .exchange()
                .expectStatus().isCreated()
                .expectBody(String.class).isEqualTo("technology-created");

        verify(technologyHandler).createTechnology(any(ServerRequest.class));
    }

    @Test
        void debeEnrutarPostTechnologyValidateCuandoSeInvocaLaRutaDeValidacion() {
        // Given
        when(technologyValidationHandler.validateTechnologies(any(ServerRequest.class)))
                .thenReturn(ServerResponse.ok().bodyValue("technology-validated"));

        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                technologyRouterRest.technologyValidationRouterFunction(technologyValidationHandler)
        ).build();

        // When / Then
        webTestClient.post()
                .uri("/technology/validate")
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class).isEqualTo("technology-validated");

        verify(technologyValidationHandler).validateTechnologies(any(ServerRequest.class));
    }

    @Test
        void debeRetornar404CuandoLaRutaNoCoincideConTechnologyRouter() {
        // Given
        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                technologyRouterRest.technologyRouterFunction(technologyHandler)
        ).build();

        // When / Then
        webTestClient.post()
                .uri("/technology/validate")
                .exchange()
                .expectStatus().isNotFound();
    }
}