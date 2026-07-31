package com.example.resilient_api.infrastructure.entrypoints.mapper;

import com.example.resilient_api.domain.model.TechnologyValidationResult;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationDTO;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationResponseDTO;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

class TechnologyValidationMapperTest {

    private static final List<Long> TECHNOLOGY_IDS = List.of(1L, 2L, 3L);
    private static final String JAVA = "Java";
    private static final String SPRING_BOOT = "Spring Boot";

    private final TechnologyValidationMapper technologyValidationMapper = new TechnologyValidationMapper();

    @Test
    void debeRetornarLosIdsCuandoLaSolicitudContieneTecnologias() {
        // Given
        TechnologyValidationDTO technologyValidationDTO = TechnologyValidationDTO.builder()
                .idTecnologies(TECHNOLOGY_IDS)
                .build();

        // When
        List<Long> result = technologyValidationMapper.toTechnologyIds(technologyValidationDTO);

        // Then
        assertIterableEquals(TECHNOLOGY_IDS, result);
    }

    @Test
    void debeMapearElResultadoDeValidacionADtoCuandoRecibeUnaTecnologia() {
        // Given
        TechnologyValidationResult technologyValidationResult = new TechnologyValidationResult(1L, JAVA);

        // When
        TechnologyValidationResponseDTO result = technologyValidationMapper.toResponseDTO(technologyValidationResult);

        // Then
        assertEquals(1L, result.getId());
        assertEquals(JAVA, result.getName());
    }

    @Test
    void debeMapearLaListaCompletaDeResultadosCuandoRecibeVariasTecnologias() {
        // Given
        List<TechnologyValidationResult> validationResults = List.of(
                new TechnologyValidationResult(1L, JAVA),
                new TechnologyValidationResult(2L, SPRING_BOOT)
        );

        // When
        List<TechnologyValidationResponseDTO> result = technologyValidationMapper.toResponseDTOList(validationResults);

        // Then
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(JAVA, result.get(0).getName());
        assertEquals(2L, result.get(1).getId());
        assertEquals(SPRING_BOOT, result.get(1).getName());
    }
}