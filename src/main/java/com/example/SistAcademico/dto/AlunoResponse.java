// AlunoResponse.java
package com.example.SistAcademico.dto;

import lombok.Data;
import java.util.Set;

@Data
public class AlunoResponse {
    private Long id;
    private String nome;
    private String email;
    private Set<Long> disciplinaIds;
}