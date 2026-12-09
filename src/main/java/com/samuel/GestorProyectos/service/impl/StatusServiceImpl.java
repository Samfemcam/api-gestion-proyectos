package com.samuel.GestorProyectos.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.samuel.GestorProyectos.exception.NotFoundException;
import com.samuel.GestorProyectos.persistence.model.Status;
import com.samuel.GestorProyectos.persistence.repository.StatusRepository;
import com.samuel.GestorProyectos.service.StatusService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StatusServiceImpl implements StatusService {

    private final StatusRepository statusRepository;

    @Override
    public List<Status> getAllStatuses() {
        return statusRepository.findAll();
    }

    @Override
    public Status getStatusById(Integer id) {
        return statusRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Estado " + id + " no encontrado"));
    }
}