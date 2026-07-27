package com.example.resilient_api.infrastructure.entrypoints.mapper;

import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TechnologyValidationMapper {
    public List<Long> toTechnologyIds(TechnologyValidationDTO dto) {
        return dto.getIdTecnologies();
    }
}