package com.samuel.GestorProyectos.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.samuel.GestorProyectos.persistence.model.Project;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProjectRepository extends JpaRepository<Project, Integer> {

    List<Project> findByProjectNameContainingIgnoreCase(String word);
    List<Project> findByStatus_StatusId(Integer statusId);
    @Query("SELECT COUNT(p) FROM Project p JOIN p.developers d WHERE d.devId = :devId")
    long countProjectsByDeveloperId(@Param("devId") Integer devId);
}