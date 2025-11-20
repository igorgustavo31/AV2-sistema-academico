package com.example.SistAcademico.controller;

import com.example.SistAcademico.entity.Aluno;
import org.springframework.web.bind.annotation.*;
import com.example.SistAcademico.service.AlunoService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public Aluno salvar(@RequestBody Aluno aluno) {return  alunoService.salvar(aluno);}

    @GetMapping
    public List<Aluno> listar(){return alunoService.listar();}

    @GetMapping("/{id}")
    public Optional<Aluno> buscar(@PathVariable long id){return alunoService.buscar(id);}

    @DeleteMapping("/{Id}")
    public void excluir(@PathVariable long id){alunoService.excluir(id);}
}