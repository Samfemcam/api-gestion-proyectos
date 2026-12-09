package com.samuel.GestorProyectos.service;

import java.util.List;

import com.samuel.GestorProyectos.persistence.model.Project;

public interface ProjectService {
    List<Project> getAllProjects();
    List<Project> searchProjectsByWord(String word);
    Project getProjectById(Integer id);
    Project createProject(Project project);
    Project updateProject(Integer id, Project project);
    void deleteProject(Integer id);
    List<Project> getProjectsByStatusId(Integer statusId);
    Project assignDeveloperToProject(Integer projectId, Integer devId);
}