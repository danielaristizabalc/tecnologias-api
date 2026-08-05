package com.example.resilient_api.infrastructure.entrypoints;

import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyDTO;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationDTO;
import com.example.resilient_api.infrastructure.entrypoints.dto.TechnologyValidationResponseDTO;
import com.example.resilient_api.infrastructure.entrypoints.handler.TechnologyHandlerImpl;
import com.example.resilient_api.infrastructure.entrypoints.handler.TechnologyValidationHandlerImpl;
import com.example.resilient_api.infrastructure.entrypoints.handler.TecnologyEliminatedHandlerImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.DELETE;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class TechnologyRouterRest {
    @Bean
    @RouterOperation(
            beanClass = TechnologyHandlerImpl.class,
            beanMethod = "createTechnology",
            operation = @Operation(
                    operationId = "createTechnology",
                    summary = "Crear tecnologia",
                    description = "Registra una tecnologia nueva y devuelve un mensaje de confirmacion.",
                    requestBody = @RequestBody(required = true,
                            content = @Content(schema = @Schema(implementation = TechnologyDTO.class))),
                    responses = {
                            @ApiResponse(responseCode = "201", description = "Tecnologia creada exitosamente",
                                    content = @Content(schema = @Schema(type = "string",
                                            example = "Technology created successfully"))),
                            @ApiResponse(responseCode = "400", description = "Parametros invalidos"),
                            @ApiResponse(responseCode = "500", description = "Error interno")
                    }
            )
    )
    public RouterFunction<ServerResponse> technologyRouterFunction(TechnologyHandlerImpl technologyHandler) {
        return route(POST("/technology"), technologyHandler::createTechnology);
    }

    @Bean
    @RouterOperation(
            beanClass = TechnologyValidationHandlerImpl.class,
            beanMethod = "validateTechnologies",
            operation = @Operation(
                    operationId = "validateTechnologies",
                    summary = "Validar tecnologias",
                    description = "Recibe una lista de ids y retorna las tecnologias existentes.",
                    requestBody = @RequestBody(required = true,
                            content = @Content(schema = @Schema(implementation = TechnologyValidationDTO.class))),
                    responses = {
                            @ApiResponse(responseCode = "200", description = "Tecnologias validadas correctamente",
                                    content = @Content(array = @ArraySchema(
                                            schema = @Schema(implementation = TechnologyValidationResponseDTO.class)))),
                            @ApiResponse(responseCode = "400", description = "Parametros invalidos"),
                            @ApiResponse(responseCode = "500", description = "Error interno")
                    }
            )
    )
    public RouterFunction<ServerResponse> technologyValidationRouterFunction(TechnologyValidationHandlerImpl technologyValidationHandler) {
        return route(POST("/technology/validate"), technologyValidationHandler::validateTechnologies);
    }

    @Bean
    RouterFunction<ServerResponse> tecnologyEliminatedRouterFunction(TecnologyEliminatedHandlerImpl handler) {
        return route(DELETE("/technology"), handler::deleteTechnology);
    }
}