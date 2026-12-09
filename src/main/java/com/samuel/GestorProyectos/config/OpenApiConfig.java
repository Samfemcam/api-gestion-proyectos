package com.samuel.GestorProyectos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI gestorProyectosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Gestor de Proyectos API")
                        .description("API REST monolítica en 3 capas para la gestión de proyectos, estados, tecnologías y programadores")
                        .version("1.0.0"));
    }
}