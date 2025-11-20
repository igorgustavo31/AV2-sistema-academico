// DisciplinaRequest.java
package com.example.SistAcademico.dto;

import lombok.Data;

@Data
public class DisciplinaRequest {
    private String nome;
    private Integer creditos;
    private Long cursoId;
    private Long professorId;
}