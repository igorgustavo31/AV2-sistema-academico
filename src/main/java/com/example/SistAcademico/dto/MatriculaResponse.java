// MatriculaResponse.java
package com.example.SistAcademico.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MatriculaResponse {
    private Long id;
    private Long alunoId;
    private Long disciplinaId;
    private LocalDate dataMatricula;
    private String situacao;
}