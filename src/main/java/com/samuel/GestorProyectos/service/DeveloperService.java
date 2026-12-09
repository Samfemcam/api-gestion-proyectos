package com.samuel.GestorProyectos.service;

import java.util.List;

import com.samuel.GestorProyectos.controller.dto.DeveloperRankingDto;
import com.samuel.GestorProyectos.persistence.model.Developer;

public interface DeveloperService {
    List<Developer> getAllDevelopers();
    Developer getDeveloperById(Integer id);
    Developer createDeveloper(Developer developer);
    void deleteDeveloper(Integer id);
    List<DeveloperRankingDto> getDevelopersRanking();
}