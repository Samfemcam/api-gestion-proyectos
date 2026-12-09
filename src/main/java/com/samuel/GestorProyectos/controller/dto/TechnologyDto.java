package com.samuel.GestorProyectos.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class TechnologyDto {
    @Schema(description = "Identificador único de la tecnología", example = "1")
    private Integer techId;
    @Schema(description = "Nombre de la tecnología (máximo 45 caracteres)", example = "Spring Boot")
    private String techName;
}