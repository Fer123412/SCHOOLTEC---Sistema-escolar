package com.sistemaescolar.service;

import java.util.ArrayList;
import java.util.List;

import com.sistemaescolar.exception.MatriculadNaoencontradaException;
import com.sistemaescolar.model.*;

public class NotaService {

    private static final double MEDIA_APROVACAO = 6.0;

    private final List<Nota> notas = new ArrayList<>();
    private final MatriculaService matriculaService;

    public NotaService(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    public Nota lancar(Aluno aluno, Disciplina disciplina, double valor, String tipo) {
        boolean matriculado = matriculaService.listarPorAluno(aluno).stream()
                .anyMatch(m -> m.getTurma().getDisciplina().equals(disciplina));

        if (!matriculado) {
            throw new MatriculadNaoencontradaException(
                aluno.getNome() + " nao esta matriculado em " + disciplina.getNome());
        }

        Nota nota = new Nota(aluno, disciplina, valor, tipo); // valida 0 a 10
        notas.add(nota);
        return nota;
    }

    public List<Nota> listar(Aluno aluno, Disciplina disciplina) {
        return notas.stream()
                .filter(n -> n.getAluno().equals(aluno)
                          && n.getDisciplina().equals(disciplina))
                .toList();
    }

    public double calcularMedia(Aluno aluno, Disciplina disciplina) {
        return listar(aluno, disciplina).stream()
                .mapToDouble(Nota::getValor)
                .average()
                .orElse(0.0);
    }

    public Situacao calcularSituacao(Aluno aluno, Disciplina disciplina) {
        if (listar(aluno, disciplina).isEmpty()) return Situacao.CURSANDO;
        return calcularMedia(aluno, disciplina) >= MEDIA_APROVACAO
                ? Situacao.APROVADO : Situacao.REPROVADO;
    }
}