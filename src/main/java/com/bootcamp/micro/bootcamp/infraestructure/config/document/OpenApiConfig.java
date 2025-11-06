package com.bootcamp.micro.bootcamp.infraestructure.config.document;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
    title = "Technology API", 
    version = "1.0", 
    description = "API para gestión de tecnologías - Microservicio reactivo"
))
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components());
    }

    @Bean
    public OpenApiCustomizer openApiCustomizer() {
        return openApi -> {
            // Technology endpoints
            openApi.path("/technology", new PathItem()
                    .post(new Operation()
                            .summary("Registrar nueva tecnología")
                            .description("Registra una nueva tecnología en el sistema. No permite duplicados por nombre.")
                            .requestBody(new RequestBody()
                                    .required(true)
                                    .description("Datos de la tecnología a registrar")
                                    .content(new Content()
                                            .addMediaType("application/json", 
                                                    new MediaType().schema(new Schema<>()
                                                            .type("object")
                                                            .addProperty("name", new Schema<>()
                                                                    .type("string")
                                                                    .example("Java")
                                                                    .description("Nombre de la tecnología (único)"))
                                                            .addProperty("description", new Schema<>()
                                                                    .type("string")
                                                                    .example("Lenguaje de programación orientado a objetos")
                                                                    .description("Descripción de la tecnología"))
                                                            .required(java.util.List.of("name", "description"))))))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Tecnología registrada exitosamente")
                                            .content(new Content()
                                                    .addMediaType("application/json", 
                                                            new MediaType().schema(new Schema<>()
                                                                    .type("object")
                                                                    .addProperty("id", new Schema<>().type("integer").example(1))
                                                                    .addProperty("name", new Schema<>().type("string").example("Java"))
                                                                    .addProperty("description", new Schema<>().type("string").example("Lenguaje de programación orientado a objetos"))))))
                                    .addApiResponse("400", new ApiResponse()
                                            .description("Error en los datos enviados o tecnología ya existe"))
                                    .addApiResponse("500", new ApiResponse()
                                            .description("Error interno del servidor")))));
        };
    }
}