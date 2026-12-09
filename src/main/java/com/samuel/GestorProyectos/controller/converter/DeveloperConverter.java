package com.samuel.GestorProyectos.controller.converter;

import org.springframework.stereotype.Component;

import com.samuel.GestorProyectos.controller.dto.DeveloperDto;
import com.samuel.GestorProyectos.persistence.model.Developer;

@Component
public class DeveloperConverter {

    public DeveloperDto convertToDto(Developer developer) {
        DeveloperDto dto = new DeveloperDto();
        dto.setDevId(developer.getDevId());
        dto.setDevName(developer.getDevName());
        dto.setDevSurname(developer.getDevSurname());
        dto.setEmail(developer.getEmail());
        dto.setLinkedinUrl(developer.getLinkedinUrl());
        dto.setGithubUrl(developer.getGithubUrl());
        return dto;
    }

    public Developer convertToEntity(DeveloperDto dto) {
        Developer developer = new Developer();
        developer.setDevId(dto.getDevId());
        developer.setDevName(dto.getDevName());
        developer.setDevSurname(dto.getDevSurname());
        developer.setEmail(dto.getEmail());
        developer.setLinkedinUrl(dto.getLinkedinUrl());
        developer.setGithubUrl(dto.getGithubUrl());
        return developer;
    }
}