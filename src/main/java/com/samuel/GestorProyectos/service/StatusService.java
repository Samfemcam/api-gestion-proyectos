package com.samuel.GestorProyectos.service;

import java.util.List;
import com.samuel.GestorProyectos.persistence.model.Status;

public interface StatusService {
    List<Status> getAllStatuses();
    Status getStatusById(Integer id);
}