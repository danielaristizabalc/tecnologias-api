package com.example.resilient_api.infrastructure.entrypoints;

import com.example.resilient_api.infrastructure.entrypoints.handler.TechnologyHandlerImpl;
import com.example.resilient_api.infrastructure.entrypoints.handler.TechnologyValidationHandlerImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class TechnologyRouterRest {
    @Bean
    public RouterFunction<ServerResponse> technologyRouterFunction(TechnologyHandlerImpl technologyHandler) {
        return route(POST("/technology"), technologyHandler::createTechnology);
    }

    @Bean
    public RouterFunction<ServerResponse> technologyValidationRouterFunction(TechnologyValidationHandlerImpl technologyValidationHandler) {
        return route(POST("/technology/validate"), technologyValidationHandler::validateTechnologies);
    }
}