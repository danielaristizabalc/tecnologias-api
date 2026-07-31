package com.example.resilient_api.infrastructure.entrypoints.handler;

import com.example.resilient_api.domain.api.TechnologyValidationServicePort;
import com.example.resilient_api.domain.enums.TechnicalMessage;
import com.example.resilient_api.domain.exceptions.BusinessException;
import com.example.resilient_api.domain.model.TechnologyValidationResult;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationDTO;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationResponseDTO;
import com.example.resilient_api.infrastructure.entrypoints.mapper.TechnologyValidationMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@ExtendWith(MockitoExtension.class)
class TechnologyValidationHandlerImplTest {

    private static final String TECHNOLOGY_VALIDATION_PATH = "/technology/validate";
    private static final List<Long> TECHNOLOGY_IDS = List.of(1L, 2L);
        private static final String SPRING_BOOT = "Spring Boot";

    @Mock
    private TechnologyValidationServicePort technologyValidationServicePort;

    @Mock
    private TechnologyValidationMapper technologyValidationMapper;

    @InjectMocks
    private TechnologyValidationHandlerImpl technologyValidationHandler;

    @Test
    void debeValidarTecnologiasCuandoLaSolicitudEsValida() {
        // Given
        TechnologyValidationDTO technologyValidationDTO = TechnologyValidationDTO.builder()
                .idTecnologies(TECHNOLOGY_IDS)
                .build();

        List<TechnologyValidationResult> validationResults = List.of(
                new TechnologyValidationResult(1L, "Java"),
                new TechnologyValidationResult(2L, SPRING_BOOT)
        );

        List<TechnologyValidationResponseDTO> expectedResponse = List.of(
                TechnologyValidationResponseDTO.builder().id(1L).name("Java").build(),
                TechnologyValidationResponseDTO.builder().id(2L).name(SPRING_BOOT).build()
        );

        when(technologyValidationMapper.toTechnologyIds(technologyValidationDTO)).thenReturn(TECHNOLOGY_IDS);
        when(technologyValidationServicePort.validateTechnologies(TECHNOLOGY_IDS)).thenReturn(Mono.just(validationResults));
        when(technologyValidationMapper.toResponseDTOList(validationResults)).thenReturn(expectedResponse);

        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                route(POST(TECHNOLOGY_VALIDATION_PATH), technologyValidationHandler::validateTechnologies)
        ).build();

        // When / Then
        webTestClient.post()
                .uri(TECHNOLOGY_VALIDATION_PATH)
                .bodyValue(technologyValidationDTO)
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.OK)
                .expectBody()
                .jsonPath("$[0].id").isEqualTo(1)
                .jsonPath("$[0].name").isEqualTo("Java")
                .jsonPath("$[1].id").isEqualTo(2)
                .jsonPath("$[1].name").isEqualTo(SPRING_BOOT);

        verify(technologyValidationMapper).toTechnologyIds(technologyValidationDTO);
        verify(technologyValidationServicePort).validateTechnologies(TECHNOLOGY_IDS);
        verify(technologyValidationMapper).toResponseDTOList(validationResults);
    }

    @Test
    void debeRetornarBadRequestCuandoOcurreUnaBusinessException() {
        // Given
        TechnologyValidationDTO technologyValidationDTO = TechnologyValidationDTO.builder()
                .idTecnologies(TECHNOLOGY_IDS)
                .build();

        when(technologyValidationMapper.toTechnologyIds(technologyValidationDTO)).thenReturn(TECHNOLOGY_IDS);
        when(technologyValidationServicePort.validateTechnologies(TECHNOLOGY_IDS))
                .thenReturn(Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_IDS_REQUIRED)));

        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                route(POST(TECHNOLOGY_VALIDATION_PATH), technologyValidationHandler::validateTechnologies)
        ).build();

        // When / Then
        webTestClient.post()
                .uri(TECHNOLOGY_VALIDATION_PATH)
                .bodyValue(technologyValidationDTO)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.code").isEqualTo(TechnicalMessage.TECHNOLOGY_IDS_REQUIRED.getCode())
                .jsonPath("$.message").isEqualTo(TechnicalMessage.TECHNOLOGY_IDS_REQUIRED.getMessage())
                .jsonPath("$.identifier").isEqualTo(TechnicalMessage.TECHNOLOGY_IDS_REQUIRED.getMessage())
                .jsonPath("$.errors[0].code").isEqualTo(TechnicalMessage.TECHNOLOGY_IDS_REQUIRED.getCode())
                .jsonPath("$.errors[0].message").isEqualTo(TechnicalMessage.TECHNOLOGY_IDS_REQUIRED.getMessage())
                .jsonPath("$.errors[0].param").isEqualTo(TechnicalMessage.TECHNOLOGY_IDS_REQUIRED.getParam());

        verify(technologyValidationMapper).toTechnologyIds(technologyValidationDTO);
        verify(technologyValidationServicePort).validateTechnologies(TECHNOLOGY_IDS);
    }

    @Test
    void debeRetornarInternalServerErrorCuandoOcurreUnaExcepcionInesperada() {
        // Given
        TechnologyValidationDTO technologyValidationDTO = TechnologyValidationDTO.builder()
                .idTecnologies(TECHNOLOGY_IDS)
                .build();

        when(technologyValidationMapper.toTechnologyIds(technologyValidationDTO)).thenReturn(TECHNOLOGY_IDS);
        when(technologyValidationServicePort.validateTechnologies(TECHNOLOGY_IDS))
                .thenReturn(Mono.error(new RuntimeException("unexpected")));

        WebTestClient webTestClient = WebTestClient.bindToRouterFunction(
                route(POST(TECHNOLOGY_VALIDATION_PATH), technologyValidationHandler::validateTechnologies)
        ).build();

        // When / Then
        webTestClient.post()
                .uri(TECHNOLOGY_VALIDATION_PATH)
                .bodyValue(technologyValidationDTO)
                .exchange()
                .expectStatus().isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR)
                .expectBody()
                .jsonPath("$.code").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getCode())
                .jsonPath("$.message").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getMessage())
                .jsonPath("$.identifier").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getMessage())
                .jsonPath("$.errors[0].code").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getCode())
                .jsonPath("$.errors[0].message").isEqualTo(TechnicalMessage.INTERNAL_ERROR.getMessage());

        verify(technologyValidationMapper).toTechnologyIds(technologyValidationDTO);
        verify(technologyValidationServicePort).validateTechnologies(TECHNOLOGY_IDS);
    }
}