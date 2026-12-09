package com.samuel.GestorProyectos.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeveloperRankingDto {

    @Schema(description = "ID del programador", example = "1")
    private Integer devId;

    @Schema(description = "Nombre del programador", example = "Ana")
    private String devName;

    @Schema(description = "Número de proyectos en los que ha trabajado", example = "2")
    private Long projectCount;
}