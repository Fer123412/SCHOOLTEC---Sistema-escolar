package com.sistemaescolar.model;
public class Nota {
    private Aluno aluno;
    private Disciplina disciplina;
    private int valor;

    public Nota(Aluno aluno, Disciplina disciplina, int valor){
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.valor = valor;
    }

    public Aluno getAluno(){
        return aluno;
    }

    public Disciplina geDisciplina(){
        return disciplina;
    }

    public int getValor(){
        return valor;
    }

    
}
