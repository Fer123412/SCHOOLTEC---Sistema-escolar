package com.sistemaescolar.model;
import java.util.*;

public class Disciplina {
    private int codigo;
    private String nome;
    private int cargaHoraria;
    private Professor professor;

    public Disciplina(int codigo, String nome, int cargaHoraria, Professor professor){
        this.codigo = codigo;
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.professor = professor;
    }

    public int getCodigo(){
        return codigo;
    }

    public String getNome(){
        return nome;
    }

    public int getCargaHoraria(){
        return cargaHoraria;
    }

    public Professor getProfessor(){
        return professor;
    }

    public static Disciplina cadastrarDisciplina(java.util.Scanner scan,List<Professor> professores ){
        System.out.print("\n=============================");
        System.out.print("\n=  CADASTRO DE DISCIPLINA   =");
        System.out.print("\n=============================");
        System.out.print("\nCodigo: ");
        int codigo = scan.nextInt();
        scan.nextLine(); // Consumir a quebra de linha pendente
        System.out.print("Nome: ");
        String nome = scan.nextLine();
        System.out.print("Carga Horária: ");
        int cargaHoraria = scan.nextInt();
        scan.nextLine(); // Consumir a quebra de linha pendente
        System.out.print("Nome do Professor: ");
        String nomeProfessor = scan.nextLine();

        Professor profbusca = null;
        for(Professor p : professores){
            if(p.getNome().equalsIgnoreCase(nomeProfessor)){
                profbusca = p;
                break;
            }
        }

        if(profbusca == null){
            System.out.print("\nProfessor nao encontrado!");
            return null;
        }

        return new Disciplina(codigo, nome, cargaHoraria, profbusca);
    }

    @Override 
    public String toString(){
        return "Código: " + codigo + "\nNome: " + nome + "\nCarga Horária: " + cargaHoraria + "\nProfessor: " + professor.getNome();
    }
}
