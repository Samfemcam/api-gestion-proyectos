package com.samuel.GestorProyectos.controller.dto;

import java.time.LocalDate;
import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ProjectDto {
    @Schema(description = "Identificador único del proyecto", example = "1")
    private Integer projectId;
    @Schema(description = "Nombre del proyecto (máximo 45 caracteres)", example = "Gestor de Proyectos DAM")
    private String projectName;
    @Schema(description = "Descripción detallada del proyecto", example = "API REST monolítica en 3 capas")
    private String description;
    @Schema(description = "Fecha de inicio del proyecto", example = "2026-09-15")
    private LocalDate startDate;
    @Schema(description = "Fecha de fin del proyecto", example = "2026-12-18")
    private LocalDate endDate;
    @Schema(description = "URL del repositorio del proyecto", example = "[https://github.com/samuel/GestorProyectos]")
    private String repositoryUrl;
    @Schema(description = "URL de la demo en funcionamiento", example = "http://localhost:8080/swagger-ui.html")
    private String demoUrl;
    @Schema(description = "URL o nombre de imagen del proyecto", example = "[https://ejemplo.com/img/gestor-proyectos.png]")
    private String picture;

    @Schema(description = "ID del estado asignado al proyecto", example = "2")
    private Integer statusId;
    @Schema(description = "Nombre del estado asignado (devuelto en consultas)", example = "En desarrollo")
    private String statusName;

    @Schema(description = "IDs de tecnologías usadas en el proyecto", example = "[1, 2, 3]")
    private Set<Integer> technologyIds;
    @Schema(description = "Detalle de tecnologías asociadas (devuelto en consultas)")
    private Set<TechnologyDto> technologies;

    @Schema(description = "IDs de programadores que trabajan en el proyecto", example = "[1, 2]")
    private Set<Integer> developerIds;
    @Schema(description = "Detalle de programadores asociados (devuelto en consultas)")
    private Set<DeveloperDto> developers;
}