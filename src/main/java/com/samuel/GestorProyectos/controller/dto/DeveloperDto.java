package com.samuel.GestorProyectos.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DeveloperDto {
    @Schema(description = "Identificador único del programador", example = "1")
    private Integer devId;
    @Schema(description = "Nombre del programador (máximo 45 caracteres)", example = "Samuel")
    private String devName;
    @Schema(description = "Apellidos del programador (máximo 45 caracteres)", example = "Camargo López")
    private String devSurname;
    @Schema(description = "Correo electrónico del programador", example = "samuel.camargo@ejemplo.com")
    private String email;
    @Schema(description = "URL del perfil de LinkedIn", example = "[https://www.linkedin.com/in/samu-camargo]")
    private String linkedinUrl;
    @Schema(description = "URL del perfil de GitHub", example = "[https://github.com/samucamargo]")
    private String githubUrl;
}