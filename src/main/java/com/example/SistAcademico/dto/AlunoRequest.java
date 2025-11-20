// AlunoRequest.java
package com.example.SistAcademico.dto;

import lombok.Data;
import java.util.Set;

@Data
public class AlunoRequest {
    private String nome;
    private String email;
    private Set<Long> disciplinaIds;
}