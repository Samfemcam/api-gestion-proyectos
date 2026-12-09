package com.samuel.GestorProyectos.controller;

import java.util.List;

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

import com.samuel.GestorProyectos.controller.converter.TechnologyConverter;
import com.samuel.GestorProyectos.controller.dto.TechnologyDto;
import com.samuel.GestorProyectos.persistence.model.Technology;
import com.samuel.GestorProyectos.service.TechnologyService;

import lombok.AllArgsConstructor;

@RestController
@CrossOrigin
@AllArgsConstructor
@RequestMapping("/api/v1/technologies")
@Tag(name = "Tecnologías", description = "Gestión de tecnologías")
public class TechnologyController {

    private final TechnologyService technologyService;
    private final TechnologyConverter technologyConverter;

    @GetMapping
    public ResponseEntity<List<TechnologyDto>> getAllTechnologies() {
        List<TechnologyDto> list = technologyService.getAllTechnologies()
                .stream()
                .map(technologyConverter::convertToDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TechnologyDto> getTechnologyById(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(technologyConverter.convertToDto(technologyService.getTechnologyById(id)));
    }

    @PostMapping
    public ResponseEntity<TechnologyDto> createTechnology(@RequestBody TechnologyDto technologyDto) {
        Technology saved = technologyService.createTechnology(technologyConverter.convertToEntity(technologyDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(technologyConverter.convertToDto(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTechnology(@PathVariable Integer id) {
        technologyService.deleteTechnology(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}