package com.example.resilient_api.infrastructure.entrypoints.handler;

import com.example.resilient_api.domain.api.TechnologyValidationServicePort;
import com.example.resilient_api.domain.enums.TechnicalMessage;
import com.example.resilient_api.domain.exceptions.BusinessException;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationDTO;
import com.example.resilient_api.infrastructure.entrypoints.mapper.TechnologyValidationMapper;
import com.example.resilient_api.infrastructure.entrypoints.util.APIResponse;
import com.example.resilient_api.infrastructure.entrypoints.util.ErrorDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class TechnologyValidationHandlerImpl {

    private final TechnologyValidationServicePort technologyValidationServicePort;
    private final TechnologyValidationMapper technologyValidationMapper;

    public Mono<ServerResponse> validateTechnologies(ServerRequest request) {
        return request.bodyToMono(TechnologyValidationDTO.class)
                .map(technologyValidationMapper::toTechnologyIds)
                .flatMap(technologyValidationServicePort::validateTechnologies)
            .map(technologyValidationMapper::toResponseDTOList)
            .flatMap(existingTechnologies -> ServerResponse.status(HttpStatus.OK).bodyValue(existingTechnologies))
            .onErrorResume(BusinessException.class, ex -> buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                TechnicalMessage.TECHNOLOGY_IDS_REQUIRED,
                List.of(ErrorDTO.builder()
                    .code(ex.getTechnicalMessage().getCode())
                    .message(ex.getTechnicalMessage().getMessage())
                    .param(ex.getTechnicalMessage().getParam())
                    .build())))
                .onErrorResume(ex -> {
                    log.error("Unexpected error occurred while validating technologies", ex);
                return buildErrorResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    TechnicalMessage.INTERNAL_ERROR,
                    List.of(ErrorDTO.builder()
                        .code(TechnicalMessage.INTERNAL_ERROR.getCode())
                        .message(TechnicalMessage.INTERNAL_ERROR.getMessage())
                        .build()));
                });
    }

        private Mono<ServerResponse> buildErrorResponse(HttpStatus httpStatus, TechnicalMessage error,
                                List<ErrorDTO> errors) {
        return Mono.defer(() -> {
            APIResponse apiErrorResponse = APIResponse
                .builder()
                .code(error.getCode())
                .message(error.getMessage())
                .identifier(error.getMessage())
                .date(Instant.now().toString())
                .errors(errors)
                .build();
            return ServerResponse.status(httpStatus)
                .bodyValue(apiErrorResponse);
        });
        }
}