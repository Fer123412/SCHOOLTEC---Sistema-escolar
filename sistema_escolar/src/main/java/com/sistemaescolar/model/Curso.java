package com.sistemaescolar.model;
import java.util.*;

public class Curso {
    private String curso;
    private int duracao;
    private List<Disciplina> disciplina;

    public Curso(String curso, int duracao, Disciplina disciplina){
        this.curso = curso;
        this.duracao = duracao;
        this.disciplina = new ArrayList<>();
    }
}
