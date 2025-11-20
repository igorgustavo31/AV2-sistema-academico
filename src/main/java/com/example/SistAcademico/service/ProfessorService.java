package com.example.SistAcademico.service;

import com.example.SistAcademico.entity.Professor;
import com.example.SistAcademico.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    private final ProfessorRepository repo;

    public ProfessorService(ProfessorRepository repo) {
        this.repo = repo;
    }

    public Professor salvar(Professor p) {
        return repo.save(p);
    }

    public List<Professor> listar() {
        return repo.findAll();
    }

    public Optional<Professor> buscar(Long id) {
        return repo.findById(id);
    }

    public Professor atualizar(Long id, Professor professorAtualizado) {
        return repo.findById(id)
                .map(p -> {
                    p.setNome(professorAtualizado.getNome());
                    p.setEmail(professorAtualizado.getEmail());
                    return repo.save(p);
                })
                .orElseThrow(() -> new RuntimeException("Professor não encontrado com id: " + id));
    }

    public void excluir(Long id) {
        repo.deleteById(id);
    }
}
