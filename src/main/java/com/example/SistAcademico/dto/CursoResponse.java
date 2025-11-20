// CursoResponse.java
package com.example.SistAcademico.dto;

import lombok.Data;
import java.util.List;

@Data
public class CursoResponse {
    private Long id;
    private String nome;
    private List<Long> disciplinaIds;
}