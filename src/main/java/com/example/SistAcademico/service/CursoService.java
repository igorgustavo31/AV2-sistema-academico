package com.example.SistAcademico.service;

import com.example.SistAcademico.entity.Curso;
import com.example.SistAcademico.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    private final CursoRepository repo;

    public CursoService(CursoRepository repo) {
        this.repo = repo;
    }

    public Curso salvar(Curso c) {
        return repo.save(c);
    }

    public Optional<Curso> buscar(Long id) {
        return repo.findById(id);
    }

    public List<Curso> listar() {
        return repo.findAll(); // aqui não precisa do cast para List<Curso>, findAll() já retorna List
    }
    public Curso atualizar(Long id, Curso cursoAtualizado) {
        return repo.findById(id)
                .map(cursoExistente -> {
                    cursoExistente.setNome(cursoAtualizado.getNome());
                    cursoExistente.setDisciplinas(cursoAtualizado.getDisciplinas());
                    return repo.save(cursoExistente);
                })
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + id));
    }

    public void excluir(Long id) {
        repo.deleteById(id);
    }
} // <- só uma chave no final
