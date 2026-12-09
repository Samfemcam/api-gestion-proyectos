package com.samuel.GestorProyectos.controller;

import java.util.List;

import com.samuel.GestorProyectos.controller.dto.DeveloperRankingDto;
import io.swagger.v3.oas.annotations.Operation;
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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.samuel.GestorProyectos.controller.converter.DeveloperConverter;
import com.samuel.GestorProyectos.controller.dto.DeveloperDto;
import com.samuel.GestorProyectos.persistence.model.Developer;
import com.samuel.GestorProyectos.service.DeveloperService;

import lombok.AllArgsConstructor;

@RestController
@CrossOrigin
@AllArgsConstructor
@RequestMapping("/api/v1/developers")
@Tag(name = "Programadores", description = "Gestión de programadores")
public class DeveloperController {

    private final DeveloperService developerService;
    private final DeveloperConverter developerConverter;

    @GetMapping
    public ResponseEntity<List<DeveloperDto>> getAllDevelopers() {
        List<DeveloperDto> list = developerService.getAllDevelopers()
                .stream()
                .map(developerConverter::convertToDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeveloperDto> getDeveloperById(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(developerConverter.convertToDto(developerService.getDeveloperById(id)));
    }

    @PostMapping
    public ResponseEntity<DeveloperDto> createDeveloper(@RequestBody DeveloperDto developerDto) {
        Developer saved = developerService.createDeveloper(developerConverter.convertToEntity(developerDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(developerConverter.convertToDto(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeveloper(@PathVariable Integer id) {
        developerService.deleteDeveloper(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Operation(
            summary = "Ranking de programadores por proyectos",
            description = "Devuelve los programadores ordenados de mayor a menor número de proyectos (incluyendo los que tienen 0)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ranking generado correctamente")
    })
    @GetMapping("/ranking")
    public ResponseEntity<List<DeveloperRankingDto>> getDevelopersRanking() {
        return ResponseEntity.status(HttpStatus.OK).body(developerService.getDevelopersRanking());
    }
}