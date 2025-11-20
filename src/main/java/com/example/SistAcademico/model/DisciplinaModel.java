package com.example.SistAcademico.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DisciplinaModel {
    private Long id;
    private String nome;
    private Integer creditos;
    private Long cursoId;
    private Long professorId;
}
