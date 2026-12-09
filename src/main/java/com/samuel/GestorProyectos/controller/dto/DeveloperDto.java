package com.samuel.GestorProyectos.controller.dto;

import lombok.Data;

@Data
public class DeveloperDto {
    private Integer devId;
    private String devName;
    private String devSurname;
    private String email;
    private String linkedinUrl;
    private String githubUrl;
}