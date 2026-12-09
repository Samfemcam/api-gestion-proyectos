package com.samuel.GestorProyectos.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.samuel.GestorProyectos.exception.NotFoundException;
import com.samuel.GestorProyectos.persistence.model.Developer;
import com.samuel.GestorProyectos.persistence.repository.DeveloperRepository;
import com.samuel.GestorProyectos.service.DeveloperService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
    }

    @Override
    public Developer getDeveloperById(Integer id) {
        return developerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Programador " + id + " no encontrado"));
    }

    @Override
    public Developer createDeveloper(Developer developer) {
        developer.setDevId(null);
        return developerRepository.save(developer);
    }

    @Override
    public void deleteDeveloper(Integer id) {
        if (!developerRepository.existsById(id)) {
            throw new NotFoundException("Programador " + id + " no encontrado");
        }
        developerRepository.deleteById(id);
    }
}