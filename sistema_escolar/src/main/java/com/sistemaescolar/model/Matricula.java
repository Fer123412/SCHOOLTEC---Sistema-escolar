package com.sistemaescolar.model;
import java.time.LocalDate;

public class Matricula {
    private final Aluno aluno;
    private final Turma turma;
    private final LocalDate dataMatricula;
    private Situacao situacao;

    public Matricula(Aluno aluno, Turma turma){
        this.aluno = aluno;
        this.turma = turma;
        this.dataMatricula = LocalDate.now();
        this.situacao = Situacao.CURSANDO;
    }

    public Aluno getAluno(){ return aluno; }
    public Turma getTurma(){ return turma; }
    public LocalDate getDataMatricula(){ return dataMatricula; }
    public Situacao getSituacao(){ return situacao; }
    public void setSituacao(Situacao s){ this.situacao = s; }

    @Override
    public String toString(){
        return aluno.getNome() + "->" + turma.getDisciplina().getNome()
        + " (turma " + turma.getCodigo() + ") | " + dataMatricula + " | " + situacao;
    }

}
