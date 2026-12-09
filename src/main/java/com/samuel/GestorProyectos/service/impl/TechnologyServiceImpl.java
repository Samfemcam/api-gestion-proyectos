package com.samuel.GestorProyectos.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.samuel.GestorProyectos.exception.NotFoundException;
import com.samuel.GestorProyectos.persistence.model.Technology;
import com.samuel.GestorProyectos.persistence.repository.TechnologyRepository;
import com.samuel.GestorProyectos.service.TechnologyService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TechnologyServiceImpl implements TechnologyService {

    private final TechnologyRepository technologyRepository;

    @Override
    public List<Technology> getAllTechnologies() {
        return technologyRepository.findAll();
    }

    @Override
    public Technology getTechnologyById(Integer id) {
        return technologyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tecnología " + id + " no encontrada"));
    }

    @Override
    public Technology createTechnology(Technology technology) {
        technology.setTechId(null);
        return technologyRepository.save(technology);
    }

    @Override
    public void deleteTechnology(Integer id) {
        if (!technologyRepository.existsById(id)) {
            throw new NotFoundException("Tecnología " + id + " no encontrada");
        }
        technologyRepository.deleteById(id);
    }
}