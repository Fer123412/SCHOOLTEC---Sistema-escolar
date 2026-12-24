package com.sistemaescolar.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Aluno extends Pessoa {
    private int matricula;
    private String curso;
    private List<Double> notas;

    public Aluno(String nome, String cpf, String dataNascimento, String email, int matricula, String curso, List<Double> notas){
        super(nome, cpf, dataNascimento, email);
        this.matricula = matricula;
        this.curso = curso;
        this.notas = (notas != null) ? notas : new ArrayList<>();
    }

    public static Aluno cadastrarAluno(Scanner sc){
        System.out.println("\n=================================");
        System.out.println("\n        CADASTRO DE ALUNO        ");
        System.out.println("\n=================================");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Data de Nascimento: ");
        String dataNascimento = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Matricula: ");
        int matricula = sc.nextInt();

        sc.nextLine(); // Consumir a quebra de linha pendente

        System.out.print("Curso: ");
        String curso = sc.nextLine();

        return new Aluno(nome, cpf, dataNascimento, email, matricula, curso, null);
    }

    @Override 
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Matricula:" + this.matricula);
        System.out.println("Curso:" + this.curso);
    }

    @Override 
    public String toString(){
        return "Aluno{" + "Nome=" + getNome() + "," + "Curso=" + this.curso + ",Matricula=" + this.matricula + "}";
    }

    //Getters e Setters
    public int getMatricula(){
        return this.matricula;
    }

    public void setMatricula(int matricula){
        this.matricula = matricula;
    }

    public String getCurso(){
        return this.curso;
    }

    public void setCurso(String curso){
        this.curso = curso;
    }

    public List<Double> getNotas(){
        return this.notas;
    }

    public void setNotas(List<Double> notas){
        this.notas = notas;
    }

}
