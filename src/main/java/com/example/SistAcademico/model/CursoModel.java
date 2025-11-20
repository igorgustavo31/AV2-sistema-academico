package com.example.SistAcademico.model;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CursoModel {
    private Long id;
    private String nome;
    private List<Long> disciplinaIds;
}
