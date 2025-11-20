package com.example.SistAcademico.model;

import lombok.*;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlunoModel {
    private Long id;
    private String nome;
    private String email;
    private Set<Long> disciplinaIds; // ids das disciplinas relacionadas
}
