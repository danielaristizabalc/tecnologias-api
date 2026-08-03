package com.example.resilient_api.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.ArraySchema;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.ObjectSchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Tecnologias API")
                        .version("v1")
                        .description("Documentacion de los endpoints de tecnologia"))
                .components(new Components()
                        .addSchemas("TechnologyDTO", new ObjectSchema()
                                .addProperty("id", new Schema<>().type("integer").format("int64").example(1L))
                                .addProperty("name", new Schema<>().type("string").example("Java"))
                                .addProperty("description", new Schema<>().type("string").example("Lenguaje orientado a objetos")))
                        .addSchemas("TechnologyValidationDTO", new ObjectSchema()
                                .addProperty("idTecnologies", new ArraySchema()
                                        .items(new Schema<>().type("integer").format("int64").example(1L))
                                        .example(java.util.List.of(1L, 2L, 3L))))
                        .addSchemas("TechnologyValidationResponseDTO", new ObjectSchema()
                                .addProperty("id", new Schema<>().type("integer").format("int64").example(1L))
                                .addProperty("name", new Schema<>().type("string").example("Java")))
                        .addSchemas("ErrorDTO", new ObjectSchema()
                                .addProperty("code", new Schema<>().type("string").example("400"))
                                .addProperty("param", new Schema<>().type("string").example("name"))
                                .addProperty("message", new Schema<>().type("string").example("Bad Parameters, please verify data")))
                        .addSchemas("APIResponse", new ObjectSchema()
                                .addProperty("code", new Schema<>().type("string").example("400"))
                                .addProperty("message", new Schema<>().type("string").example("Bad Parameters, please verify data"))
                                .addProperty("identifier", new Schema<>().type("string").example("Technology created successfully"))
                                .addProperty("date", new Schema<>().type("string").example("2026-08-03T00:00:00Z"))
                                .addProperty("errors", new ArraySchema().items(new Schema<>().$ref("#/components/schemas/ErrorDTO")))))
                .paths(technologyPaths());
    }

    private Paths technologyPaths() {
        Paths paths = new Paths();

        paths.addPathItem("/technology", new PathItem().post(new Operation()
                .summary("Crear tecnologia")
                .description("Registra una tecnologia nueva y devuelve un mensaje de confirmacion.")
                .operationId("createTechnology")
                .requestBody(new RequestBody().required(true).content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(new Schema<>().$ref("#/components/schemas/TechnologyDTO")))))
                .responses(new ApiResponses()
                        .addApiResponse("201", new ApiResponse()
                                .description("Tecnologia creada exitosamente")
                                .content(new Content().addMediaType("text/plain", new MediaType()
                                        .schema(new StringSchema().example("Technology created successfully")))))
                        .addApiResponse("400", new ApiResponse()
                                .description("Parametros invalidos")
                                .content(new Content().addMediaType("application/json", new MediaType()
                                        .schema(new Schema<>().$ref("#/components/schemas/APIResponse")))))
                        .addApiResponse("500", new ApiResponse()
                                .description("Error interno")
                                .content(new Content().addMediaType("application/json", new MediaType()
                                        .schema(new Schema<>().$ref("#/components/schemas/APIResponse"))))))));

        paths.addPathItem("/technology/validate", new PathItem().post(new Operation()
                .summary("Validar tecnologias")
                .description("Recibe una lista de ids y retorna las tecnologias existentes.")
                .operationId("validateTechnologies")
                .requestBody(new RequestBody().required(true).content(new Content()
                        .addMediaType("application/json", new MediaType()
                                .schema(new Schema<>().$ref("#/components/schemas/TechnologyValidationDTO")))))
                .responses(new ApiResponses()
                        .addApiResponse("200", new ApiResponse()
                                .description("Tecnologias validadas correctamente")
                                .content(new Content().addMediaType("application/json", new MediaType()
                                        .schema(new ArraySchema()
                                                .items(new Schema<>().$ref("#/components/schemas/TechnologyValidationResponseDTO"))))))
                        .addApiResponse("400", new ApiResponse()
                                .description("Parametros invalidos")
                                .content(new Content().addMediaType("application/json", new MediaType()
                                        .schema(new Schema<>().$ref("#/components/schemas/APIResponse")))))
                        .addApiResponse("500", new ApiResponse()
                                .description("Error interno")
                                .content(new Content().addMediaType("application/json", new MediaType()
                                        .schema(new Schema<>().$ref("#/components/schemas/APIResponse"))))))));

        return paths;
    }
}