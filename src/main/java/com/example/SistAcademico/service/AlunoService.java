package com.example.SistAcademico.service;

import com.example.SistAcademico.entity.Aluno;
import org.springframework.stereotype.Service;
import com.example.SistAcademico.repository.AlunoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    private final AlunoRepository repo;

    public AlunoService(AlunoRepository repo) {
        this.repo = repo;
    }

    public Aluno salvar(Aluno a) {
        return repo.save(a);
    }

    public Optional<Aluno> buscar(Long id) {
        return repo.findById(id);
    }

    public List<Aluno> listar() {
        return repo.findAll();
    }

    public void excluir(Long id) {
        repo.deleteById(id);
    }
}
