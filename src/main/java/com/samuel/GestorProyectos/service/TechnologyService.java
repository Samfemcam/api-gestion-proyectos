package com.samuel.GestorProyectos.service;

import java.util.List;
import com.samuel.GestorProyectos.persistence.model.Technology;

public interface TechnologyService {
    List<Technology> getAllTechnologies();
    Technology getTechnologyById(Integer id);
    Technology createTechnology(Technology technology);
    void deleteTechnology(Integer id);
}