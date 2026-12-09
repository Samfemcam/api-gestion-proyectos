package com.samuel.GestorProyectos.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samuel.GestorProyectos.persistence.model.Technology;

public interface TechnologyRepository extends JpaRepository<Technology, Integer> {
}