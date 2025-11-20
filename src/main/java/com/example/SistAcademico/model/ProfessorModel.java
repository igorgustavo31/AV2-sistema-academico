package com.example.SistAcademico.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfessorModel {
    private Long id;
    private String nome;
    private String email;
}
