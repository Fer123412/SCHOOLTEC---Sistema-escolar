package com.sistemaescolar.model;
import java.time.LocalDate;

public class Matricula {
    private Aluno aluno;
    private LocalDate dataMatricula;
    private Situacao situacao;

    public Matricula(Aluno aluno, LocalDate dataMatricula, Situacao  situacao){
        this.aluno = aluno;
        this.dataMatricula = dataMatricula;
        this.situacao = situacao;
    }

    

}
