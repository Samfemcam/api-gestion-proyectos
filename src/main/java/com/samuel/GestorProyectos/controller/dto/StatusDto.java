package com.samuel.GestorProyectos.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class StatusDto {
    @Schema(description = "Identificador único del estado", example = "1")
    private Integer statusId;
    @Schema(description = "Nombre del estado (máximo 25 caracteres)", example = "En desarrollo")
    private String statusName;
}