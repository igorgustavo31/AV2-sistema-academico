// DisciplinaResponse.java
package com.example.SistAcademico.dto;

import lombok.Data;

@Data
public class DisciplinaResponse {
    private Long id;
    private String nome;
    private Integer creditos;
    private Long cursoId;
    private Long professorId;
}