package com.samuel.GestorProyectos.controller.converter;

import org.springframework.stereotype.Component;

import com.samuel.GestorProyectos.controller.dto.StatusDto;
import com.samuel.GestorProyectos.persistence.model.Status;

@Component
public class StatusConverter {

    public StatusDto convertToDto(Status status) {
        StatusDto dto = new StatusDto();
        dto.setStatusId(status.getStatusId());
        dto.setStatusName(status.getStatusName());
        return dto;
    }

    public Status convertToEntity(StatusDto dto) {
        Status status = new Status();
        status.setStatusId(dto.getStatusId());
        status.setStatusName(dto.getStatusName());
        return status;
    }
}