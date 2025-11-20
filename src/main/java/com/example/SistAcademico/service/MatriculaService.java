package com.example.SistAcademico.service;

import com.example.SistAcademico.entity.Aluno;
import com.example.SistAcademico.entity.Disciplina;
import com.example.SistAcademico.entity.Matricula;
import com.example.SistAcademico.repository.AlunoRepository;
import com.example.SistAcademico.repository.DisciplinaRepository;
import com.example.SistAcademico.repository.MatriculaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepo;
    private final AlunoRepository alunoRepo;
    private final DisciplinaRepository disciplinaRepo;

    public MatriculaService(MatriculaRepository matriculaRepo, AlunoRepository alunoRepo, DisciplinaRepository disciplinaRepo) {
        this.matriculaRepo = matriculaRepo;
        this.alunoRepo = alunoRepo;
        this.disciplinaRepo = disciplinaRepo;
    }

    public Matricula realizarMatricula(Long alunoId, Long disciplinaId) {

        Aluno aluno = alunoRepo.findById(alunoId)
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado com ID: " + alunoId));

        Disciplina disciplina = disciplinaRepo.findById(disciplinaId)
                .orElseThrow(() -> new EntityNotFoundException("Disciplina não encontrada com ID: " + disciplinaId));

        Matricula novaMatricula = new Matricula();
        novaMatricula.setAluno(aluno);
        novaMatricula.setDisciplina(disciplina);

        return matriculaRepo.save(novaMatricula);
    }

    public List<Matricula> listar() {
        return matriculaRepo.findAll();
    }

    public Optional<Matricula> buscar(Long id) {
        return matriculaRepo.findById(id);
    }

    public Matricula atualizar(Long id, Matricula matriculaAtualizada) {
        return matriculaRepo.findById(id)
                .map(m -> {
                    m.setAluno(matriculaAtualizada.getAluno());
                    m.setDisciplina(matriculaAtualizada.getDisciplina());
                    m.setDataMatricula(matriculaAtualizada.getDataMatricula());
                    return matriculaRepo.save(m);
                })
                .orElseThrow(() -> new EntityNotFoundException("Matrícula não encontrada com id: " + id));
    }

    public void excluir(Long id) {
        matriculaRepo.deleteById(id);
    }
}