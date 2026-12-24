package com.sistemaescolar.model;
import com.sistemaescolar.exception.*;

public class Nota {
    private final Aluno aluno;
    private final Disciplina disciplina;
    private final double valor;
    private final String tipo;   // "P1", "P2", "Trabalho"...

    public Nota(Aluno aluno, Disciplina disciplina, double valor, String tipo) {
        if (valor < 0 || valor > 10) {
            throw new NotaInvalidaException("A nota deve estar entre 0 e 10.");
        }
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Tipo da nota e obrigatorio.");
        }
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.valor = valor;
        this.tipo = tipo;
    }

    public Aluno getAluno()           { return aluno; }
    public Disciplina getDisciplina() { return disciplina; }
    public double getValor()          { return valor; }
    public String getTipo()           { return tipo; }

    @Override
    public String toString() {
        return tipo + ": " + String.format("%.1f", valor);
    }
}
