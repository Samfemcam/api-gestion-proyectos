package com.samuel.GestorProyectos.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.samuel.GestorProyectos.controller.converter.ProjectConverter;
import com.samuel.GestorProyectos.controller.dto.ProjectDto;
import com.samuel.GestorProyectos.persistence.model.Project;
import com.samuel.GestorProyectos.service.ProjectService;

import lombok.AllArgsConstructor;

@RestController
@CrossOrigin
@AllArgsConstructor
@RequestMapping("/api/v1/projects")
@Tag(name = "Proyectos", description = "Gestión de proyectos y sus relaciones")
public class ProjectController {

    private final ProjectService projectService;
    private final ProjectConverter projectConverter;

    @GetMapping
    public ResponseEntity<List<ProjectDto>> getAllProjects() {
        List<ProjectDto> list = projectService.getAllProjects()
                .stream()
                .map(projectConverter::convertToDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @GetMapping("/{word}")
    public ResponseEntity<List<ProjectDto>> getProjectsByWord(@PathVariable String word) {
        List<ProjectDto> list = projectService.searchProjectsByWord(word)
                .stream()
                .map(projectConverter::convertToDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @PostMapping
    public ResponseEntity<ProjectDto> createProject(@RequestBody ProjectDto projectDto) {
        Project saved = projectService.createProject(projectConverter.convertToEntity(projectDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(projectConverter.convertToDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectDto> updateProject(@PathVariable Integer id, @RequestBody ProjectDto projectDto) {
        Project updated = projectService.updateProject(id, projectConverter.convertToEntity(projectDto));
        return ResponseEntity.status(HttpStatus.OK).body(projectConverter.convertToDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Integer id) {
        projectService.deleteProject(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Operation(
            summary = "Listar proyectos por estado",
            description = "Devuelve los proyectos que tienen el estado indicado"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado de proyectos del estado"),
            @ApiResponse(responseCode = "404", description = "Estado no encontrado")
    })
    @GetMapping("/status/{statusId}")
    public ResponseEntity<List<ProjectDto>> getProjectsByStatus(
            @Parameter(description = "ID del estado", example = "2")
            @PathVariable Integer statusId) {
        List<ProjectDto> list = projectService.getProjectsByStatusId(statusId)
                .stream()
                .map(projectConverter::convertToDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @Operation(
            summary = "Asignar programador a un proyecto",
            description = "Vincula un programador existente a un proyecto existente"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Programador asignado correctamente"),
            @ApiResponse(responseCode = "404", description = "Proyecto o programador no encontrado")
    })
    @PostMapping("/{projectId}/developers/{devId}")
    public ResponseEntity<ProjectDto> assignDeveloper(
            @Parameter(description = "ID del proyecto", example = "1")
            @PathVariable Integer projectId,
            @Parameter(description = "ID del programador", example = "3")
            @PathVariable Integer devId) {
        Project updated = projectService.assignDeveloperToProject(projectId, devId);
        return ResponseEntity.status(HttpStatus.OK).body(projectConverter.convertToDto(updated));
    }
}