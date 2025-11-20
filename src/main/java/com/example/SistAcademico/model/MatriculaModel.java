package com.example.SistAcademico.model;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatriculaModel {
    private Long id;
    private Long alunoId;
    private Long disciplinaId;
    private LocalDate dataMatricula;
    private String situacao;
}
