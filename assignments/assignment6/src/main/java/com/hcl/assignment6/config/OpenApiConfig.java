package com.hcl.assignment6.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI 3 metadata configuration exposed at /v3/api-docs and /swagger-ui.html.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI studentServiceOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management REST API")
                        .version("1.0.0")
                        .description("Assignment 6 — Spring Core, Spring Boot, JPA, Bean Validation, @ControllerAdvice, and OpenAPI REST API for managing student records.")
                        .contact(new Contact()
                                .name("SMANMATHAN")
                                .email("manmadhansiva2005@gmail.com")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Local Development Server")
                ));
    }
}
