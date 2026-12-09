package com.samuel.GestorProyectos.controller.dto;

import java.time.LocalDate;
import java.util.Set;

import lombok.Data;

@Data
public class ProjectDto {
    private Integer projectId;
    private String projectName;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String repositoryUrl;
    private String demoUrl;
    private String picture;

    private Integer statusId;
    private String statusName;

    private Set<Integer> technologyIds;
    private Set<TechnologyDto> technologies;

    private Set<Integer> developerIds;
    private Set<DeveloperDto> developers;
}