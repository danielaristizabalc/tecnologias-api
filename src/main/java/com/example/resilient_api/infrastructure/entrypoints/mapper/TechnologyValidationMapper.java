package com.example.resilient_api.infrastructure.entrypoints.mapper;

import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationDTO;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationResponseDTO;
import com.example.resilient_api.domain.model.TechnologyValidationResult;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TechnologyValidationMapper {
    public List<Long> toTechnologyIds(TechnologyValidationDTO dto) {
        return dto.getIdTecnologies();
    }

    public TechnologyValidationResponseDTO toResponseDTO(TechnologyValidationResult technologyValidationResult) {
        return TechnologyValidationResponseDTO.builder()
                .id(technologyValidationResult.id())
                .name(technologyValidationResult.name())
                .build();
    }

    public List<TechnologyValidationResponseDTO> toResponseDTOList(List<TechnologyValidationResult> technologyValidationResults) {
        return technologyValidationResults.stream()
                .map(this::toResponseDTO)
                .toList();
    }
}