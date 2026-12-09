package com.samuel.GestorProyectos.controller.converter;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.samuel.GestorProyectos.controller.dto.DeveloperDto;
import com.samuel.GestorProyectos.controller.dto.ProjectDto;
import com.samuel.GestorProyectos.controller.dto.TechnologyDto;
import com.samuel.GestorProyectos.persistence.model.Developer;
import com.samuel.GestorProyectos.persistence.model.Project;
import com.samuel.GestorProyectos.persistence.model.Status;
import com.samuel.GestorProyectos.persistence.model.Technology;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ProjectConverter {

    private final TechnologyConverter technologyConverter;
    private final DeveloperConverter developerConverter;

    public ProjectDto convertToDto(Project project) {
        ProjectDto dto = new ProjectDto();
        dto.setProjectId(project.getProjectId());
        dto.setProjectName(project.getProjectName());
        dto.setDescription(project.getDescription());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        dto.setRepositoryUrl(project.getRepositoryUrl());
        dto.setDemoUrl(project.getDemoUrl());
        dto.setPicture(project.getPicture());

        if (project.getStatus() != null) {
            dto.setStatusId(project.getStatus().getStatusId());
            dto.setStatusName(project.getStatus().getStatusName());
        }

        Set<TechnologyDto> techDtos = new HashSet<>();
        Set<Integer> techIds = new HashSet<>();
        if (project.getTechnologies() != null) {
            for (Technology t : project.getTechnologies()) {
                techDtos.add(technologyConverter.convertToDto(t));
                techIds.add(t.getTechId());
            }
        }
        dto.setTechnologies(techDtos);
        dto.setTechnologyIds(techIds);

        Set<DeveloperDto> devDtos = new HashSet<>();
        Set<Integer> devIds = new HashSet<>();
        if (project.getDevelopers() != null) {
            for (Developer d : project.getDevelopers()) {
                devDtos.add(developerConverter.convertToDto(d));
                devIds.add(d.getDevId());
            }
        }
        dto.setDevelopers(devDtos);
        dto.setDeveloperIds(devIds);

        return dto;
    }

    public Project convertToEntity(ProjectDto dto) {
        Project project = new Project();
        project.setProjectId(dto.getProjectId());
        project.setProjectName(dto.getProjectName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setRepositoryUrl(dto.getRepositoryUrl());
        project.setDemoUrl(dto.getDemoUrl());
        project.setPicture(dto.getPicture());

        if (dto.getStatusId() != null) {
            Status status = new Status();
            status.setStatusId(dto.getStatusId());
            project.setStatus(status);
        }

        if (dto.getTechnologyIds() != null) {
            Set<Technology> techs = new HashSet<>();
            for (Integer techId : dto.getTechnologyIds()) {
                Technology tech = new Technology();
                tech.setTechId(techId);
                techs.add(tech);
            }
            project.setTechnologies(techs);
        }

        if (dto.getDeveloperIds() != null) {
            Set<Developer> devs = new HashSet<>();
            for (Integer devId : dto.getDeveloperIds()) {
                Developer dev = new Developer();
                dev.setDevId(devId);
                devs.add(dev);
            }
            project.setDevelopers(devs);
        }

        return project;
    }
}