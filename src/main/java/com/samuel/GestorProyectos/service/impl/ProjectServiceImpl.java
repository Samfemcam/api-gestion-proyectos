package com.samuel.GestorProyectos.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.samuel.GestorProyectos.exception.NotFoundException;
import com.samuel.GestorProyectos.persistence.model.Developer;
import com.samuel.GestorProyectos.persistence.model.Project;
import com.samuel.GestorProyectos.persistence.model.Status;
import com.samuel.GestorProyectos.persistence.model.Technology;
import com.samuel.GestorProyectos.persistence.repository.DeveloperRepository;
import com.samuel.GestorProyectos.persistence.repository.ProjectRepository;
import com.samuel.GestorProyectos.persistence.repository.StatusRepository;
import com.samuel.GestorProyectos.persistence.repository.TechnologyRepository;
import com.samuel.GestorProyectos.service.ProjectService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final StatusRepository statusRepository;
    private final TechnologyRepository technologyRepository;
    private final DeveloperRepository developerRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Project> searchProjectsByWord(String word) {
        return projectRepository.findByProjectNameContainingIgnoreCase(word);
    }

    @Override
    @Transactional(readOnly = true)
    public Project getProjectById(Integer id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proyecto " + id + " no encontrado"));
    }

    @Override
    @Transactional
    public Project createProject(Project project) {
        project.setProjectId(null);
        project.setStatus(resolveStatus(project.getStatus()));
        project.setTechnologies(resolveTechnologies(project.getTechnologies()));
        project.setDevelopers(resolveDevelopers(project.getDevelopers()));
        return projectRepository.save(project);
    }

    @Override
    @Transactional
    public Project updateProject(Integer id, Project project) {
        Project existing = projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proyecto " + id + " no encontrado"));

        existing.setProjectName(project.getProjectName());
        existing.setDescription(project.getDescription());
        existing.setStartDate(project.getStartDate());
        existing.setEndDate(project.getEndDate());
        existing.setRepositoryUrl(project.getRepositoryUrl());
        existing.setDemoUrl(project.getDemoUrl());
        existing.setPicture(project.getPicture());
        existing.setStatus(resolveStatus(project.getStatus()));
        existing.setTechnologies(resolveTechnologies(project.getTechnologies()));
        existing.setDevelopers(resolveDevelopers(project.getDevelopers()));

        return projectRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteProject(Integer id) {
        Project existing = projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proyecto " + id + " no encontrado"));

        existing.getTechnologies().clear();
        existing.getDevelopers().clear();
        projectRepository.saveAndFlush(existing);
        projectRepository.delete(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Project> getProjectsByStatusId(Integer statusId) {
        if (!statusRepository.existsById(statusId)) {
            throw new NotFoundException("Estado " + statusId + " no encontrado");
        }
        return projectRepository.findByStatus_StatusId(statusId);
    }

    @Override
    @Transactional
    public Project assignDeveloperToProject(Integer projectId, Integer devId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new NotFoundException("Proyecto " + projectId + " no encontrado"));
        Developer developer = developerRepository.findById(devId)
                .orElseThrow(() -> new NotFoundException("Programador " + devId + " no encontrado"));

        project.getDevelopers().add(developer);
        return projectRepository.save(project);
    }

    private Status resolveStatus(Status status) {
        if (status == null || status.getStatusId() == null) {
            return null;
        }
        Integer statusId = status.getStatusId();
        return statusRepository.findById(statusId)
                .orElseThrow(() -> new NotFoundException("Estado " + statusId + " no encontrado"));
    }

    private Set<Technology> resolveTechnologies(Set<Technology> technologies) {
        Set<Technology> resolved = new HashSet<>();
        if (technologies == null) {
            return resolved;
        }
        for (Technology t : technologies) {
            if (t == null || t.getTechId() == null) {
                continue;
            }
            Integer techId = t.getTechId();
            Technology found = technologyRepository.findById(techId)
                    .orElseThrow(() -> new NotFoundException("Tecnología " + techId + " no encontrada"));
            resolved.add(found);
        }
        return resolved;
    }

    private Set<Developer> resolveDevelopers(Set<Developer> developers) {
        Set<Developer> resolved = new HashSet<>();
        if (developers == null) {
            return resolved;
        }
        for (Developer d : developers) {
            if (d == null || d.getDevId() == null) {
                continue;
            }
            Integer devId = d.getDevId();
            Developer found = developerRepository.findById(devId)
                    .orElseThrow(() -> new NotFoundException("Programador " + devId + " no encontrado"));
            resolved.add(found);
        }
        return resolved;
    }
}
