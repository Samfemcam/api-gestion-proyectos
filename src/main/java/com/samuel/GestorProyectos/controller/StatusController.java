package com.samuel.GestorProyectos.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.samuel.GestorProyectos.controller.converter.StatusConverter;
import com.samuel.GestorProyectos.controller.dto.StatusDto;
import com.samuel.GestorProyectos.service.StatusService;

import lombok.AllArgsConstructor;

@RestController
@CrossOrigin
@AllArgsConstructor
@RequestMapping("/api/v1/statuses")
@Tag(name = "Estados", description = "Consulta de estados de proyectos")
public class StatusController {

    private final StatusService statusService;
    private final StatusConverter statusConverter;

    @GetMapping
    public ResponseEntity<List<StatusDto>> getAllStatuses() {
        List<StatusDto> list = statusService.getAllStatuses()
                .stream()
                .map(statusConverter::convertToDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StatusDto> getStatusById(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(statusConverter.convertToDto(statusService.getStatusById(id)));
    }
}