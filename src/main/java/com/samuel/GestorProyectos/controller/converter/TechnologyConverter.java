package com.samuel.GestorProyectos.controller.converter;

import org.springframework.stereotype.Component;

import com.samuel.GestorProyectos.controller.dto.TechnologyDto;
import com.samuel.GestorProyectos.persistence.model.Technology;

@Component
public class TechnologyConverter {

    public TechnologyDto convertToDto(Technology technology) {
        TechnologyDto dto = new TechnologyDto();
        dto.setTechId(technology.getTechId());
        dto.setTechName(technology.getTechName());
        return dto;
    }

    public Technology convertToEntity(TechnologyDto dto) {
        Technology technology = new Technology();
        technology.setTechId(dto.getTechId());
        technology.setTechName(dto.getTechName());
        return technology;
    }
}