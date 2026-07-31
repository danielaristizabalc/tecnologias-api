package com.example.resilient_api.infrastructure.entrypoints.handler;

import com.example.resilient_api.domain.enums.TechnicalMessage;
import com.example.resilient_api.domain.exceptions.BusinessException;
import com.example.resilient_api.domain.model.Technology;
import com.example.resilient_api.domain.api.TechnologyServicePort;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyDTO;
import com.example.resilient_api.infrastructure.entrypoints.mapper.TechnologyMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;

import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@ExtendWith(MockitoExtension.class)
class TechnologyHandlerImplTest {

        private static final String TECHNOLOGY_PATH = "/technology";
        private static final String TECHNOLOGY_DESCRIPTION = "Backend language";

    @Mock
    private TechnologyServicePort technologyServicePort;

    @Mock
    private TechnologyMapper technologyMapper;

    @InjectMocks
    private TechnologyHandlerImpl technologyHandler;

    @Test
    void debeCrearTecnologiaCuandoLaSolicitudEsValida() {
        // Given
        TechnologyDTO technologyDTO = TechnologyDTO.builder()
                .name("Java")
                .description(TECHNOLOGY_DESCRIPTION)
                .build();

        Technology technology = new Technology(null, "Java", TECHNOLOGY_DESCRIPTION);

        when(technologyMapper.technologyDTOToTechnology(technologyDTO)).thenReturn(technology);
        when(technologyServicePort.registerTechnology(technology)).thenReturn(Mono.just(technology));

        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                route(POST(TECHNOLOGY_PATH), technologyHandler::createTechnology)
        ).build();

        // When / Then
        webTestClient.post()
                .uri(TECHNOLOGY_PATH)
                .bodyValue(technologyDTO)
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.CREATED)
                .expectBody(String.class).isEqualTo(TechnicalMessage.TECHNOLOGY_CREATED.getMessage());

        verify(technologyMapper).technologyDTOToTechnology(technologyDTO);
        verify(technologyServicePort).registerTechnology(technology);
    }

    @Test
    void debeRetornarBadRequestCuandoOcurreUnaBusinessException() {
        // Given
        TechnologyDTO technologyDTO = TechnologyDTO.builder()
                .name("Java")
                .description(TECHNOLOGY_DESCRIPTION)
                .build();

        Technology technology = new Technology(null, "Java", TECHNOLOGY_DESCRIPTION);

        when(technologyMapper.technologyDTOToTechnology(technologyDTO)).thenReturn(technology);
        when(technologyServicePort.registerTechnology(technology))
                .thenReturn(Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_ALREADY_EXISTS)));

        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                route(POST(TECHNOLOGY_PATH), technologyHandler::createTechnology)
        ).build();

        // When / Then
        webTestClient.post()
                .uri(TECHNOLOGY_PATH)
                .bodyValue(technologyDTO)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.code").isEqualTo(TechnicalMessage.INVALID_PARAMETERS.getCode())
                .jsonPath("$.message").isEqualTo(TechnicalMessage.INVALID_PARAMETERS.getMessage())
                .jsonPath("$.identifier").isEqualTo(TechnicalMessage.TECHNOLOGY_CREATED.getMessage())
                .jsonPath("$.errors[0].code").isEqualTo(TechnicalMessage.TECHNOLOGY_ALREADY_EXISTS.getCode())
                .jsonPath("$.errors[0].message").isEqualTo(TechnicalMessage.TECHNOLOGY_ALREADY_EXISTS.getMessage())
                .jsonPath("$.errors[0].param").doesNotExist();

        verify(technologyMapper).technologyDTOToTechnology(technologyDTO);
        verify(technologyServicePort).registerTechnology(technology);
    }

    @Test
    void debeRetornarInternalServerErrorCuandoOcurreUnaExcepcionInesperada() {
        // Given
        TechnologyDTO technologyDTO = TechnologyDTO.builder()
                .name("Java")
                .description(TECHNOLOGY_DESCRIPTION)
                .build();

        Technology technology = new Technology(null, "Java", TECHNOLOGY_DESCRIPTION);

        when(technologyMapper.technologyDTOToTechnology(technologyDTO)).thenReturn(technology);
        when(technologyServicePort.registerTechnology(technology))
                .thenReturn(Mono.error(new RuntimeException("unexpected")));

        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                route(POST(TECHNOLOGY_PATH), technologyHandler::createTechnology)
        ).build();

        // When / Then
        webTestClient.post()
                .uri(TECHNOLOGY_PATH)
                .bodyValue(technologyDTO)
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR)
                .expectBody()
                .jsonPath("$.code").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getCode())
                .jsonPath("$.message").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getMessage())
                .jsonPath("$.identifier").isEqualTo(TechnicalMessage.TECHNOLOGY_CREATED.getMessage())
                .jsonPath("$.errors[0].code").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getCode())
                .jsonPath("$.errors[0].message").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getMessage());

        verify(technologyMapper).technologyDTOToTechnology(technologyDTO);
        verify(technologyServicePort).registerTechnology(technology);
    }
}