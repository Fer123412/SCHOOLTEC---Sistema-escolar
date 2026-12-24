package com.sistemaescolar.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.sistemaescolar.exception.MatriculaDuplicadaException;
import com.sistemaescolar.model.*;

public class MatriculaService {

    private final List<Matricula> matriculas = new ArrayList<>();

    public Matricula matricular(Aluno aluno, Turma turma) {
        if (aluno == null || turma == null) {
            throw new IllegalArgumentException("Aluno e turma sao obrigatorios.");
        }
        if (buscar(aluno, turma).isPresent()) {
            throw new MatriculaDuplicadaException(
                aluno.getNome() + " ja esta matriculado nesta turma.");
        }
        Matricula m = new Matricula(aluno, turma);
        matriculas.add(m);
        turma.adicionarAluno(aluno);   // mantem a turma sincronizada
        return m;
    }

    public Optional<Matricula> buscar(Aluno aluno, Turma turma) {
        return matriculas.stream()
                .filter(m -> m.getAluno().equals(aluno)
                          && m.getTurma().equals(turma))
                .findFirst();
    }

    public List<Matricula> listar() {
        return Collections.unmodifiableList(matriculas);
    }

    public List<Matricula> listarPorAluno(Aluno aluno) {
        return matriculas.stream()
                .filter(m -> m.getAluno().equals(aluno))
                .toList();
    }
}