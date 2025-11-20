package com.example.SistAcademico.controller;

import com.example.SistAcademico.dto.MatriculaRequest; // <--- PRECISA CRIAR ESTE DTO!
import com.example.SistAcademico.entity.Matricula;
import com.example.SistAcademico.service.MatriculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/matriculas")
@RequiredArgsConstructor
public class MatriculaController {

    private final MatriculaService service;

    @GetMapping
    public List<Matricula> listar() {
        // CORREÇÃO: Chamando o método 'listar' no Service
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Matricula> criar(@RequestBody MatriculaRequest request) { // <--- Recebe o DTO

        // CHAMA A NOVA LÓGICA: Envia os IDs para o Service processar
        Matricula novaMatricula = service.realizarMatricula(
                request.getAlunoId(),
                request.getDisciplinaId()
        );

        // Retorna o status 201 Created
        return ResponseEntity.status(HttpStatus.CREATED).body(novaMatricula);
    }

    @GetMapping("/{id}")
    public Optional<Matricula> buscarPorId(@PathVariable Long id) {
        // CORREÇÃO: Chamando o método 'buscar' no Service
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public Matricula atualizar(@PathVariable Long id, @RequestBody Matricula matricula) {
        // Mantido o método original, mas verifique se o Service.atualizar está correto
        return service.atualizar(id, matricula);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.excluir(id);
    }
}