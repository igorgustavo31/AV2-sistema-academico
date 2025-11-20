package com.example.SistAcademico.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.SistAcademico.repository.DisciplinaRepository;
import com.example.SistAcademico.entity.Disciplina;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final DisciplinaRepository repository;

    public List<Disciplina> listarTodas() {
        return repository.findAll();
    }

    public Optional<Disciplina> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Disciplina salvar(Disciplina disciplina) {
        return repository.save(disciplina);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
