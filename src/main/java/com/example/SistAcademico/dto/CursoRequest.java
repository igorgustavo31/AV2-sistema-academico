// CursoRequest.java
package com.example.SistAcademico.dto;

import lombok.Data;
import java.util.List;

@Data
public class CursoRequest {
    private String nome;
    private List<Long> disciplinaIds;
}