package com.samuel.GestorProyectos.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.samuel.GestorProyectos.persistence.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer> {

    List<Project> findByProjectNameContainingIgnoreCase(String word);
}