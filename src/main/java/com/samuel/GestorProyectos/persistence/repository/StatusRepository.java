package com.samuel.GestorProyectos.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samuel.GestorProyectos.persistence.model.Status;

public interface StatusRepository extends JpaRepository<Status, Integer> {
}
