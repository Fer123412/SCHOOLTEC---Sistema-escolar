package com.sistemaescolar.model;
import java.util.List;
import java.util.Scanner;

public class Professor extends Pessoa{
    private int registro;
    private String especialidade;
    private List<Disciplina> disciplinas;
    
    public Professor(String nome, String cpf, String dataNascimento, String email, int registro, String especialidade){
        super(nome, cpf,dataNascimento, email);
        if(registro == 0){
            throw new IllegalArgumentException("Registro nao pode ser nulo ou vazio.");
        }
        if(especialidade == null || especialidade.isEmpty()){
            throw new IllegalArgumentException("Especialidade nao pode ser nula ou vazia.");
        }
        this.registro = registro;
        this.especialidade = especialidade;
    }

    public static Professor cadastrarProfessor(Scanner sc){
        System.out.println("\n=================================");
        System.out.println("\n      CADASTRO DE PROFESSOR      ");
        System.out.println("\n=================================");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Data de Nascimento: ");
        String dataNascimento = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Registro: ");
        int registro = sc.nextInt();

        sc.nextLine();

        System.out.print("Especialidade: ");
        String especialidade = sc.nextLine();

        return new Professor(nome, cpf, dataNascimento, email, registro, especialidade);
    }

    @Override
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Registro:" + this.registro);
        System.out.println("Especialidade:" + this.especialidade);
        System.out.println("Disciplinas:");
        if(disciplinas == null || disciplinas.isEmpty()){
            System.out.println("Nenhuma disciplina cadastrada.");
        }else{
            for(Disciplina d : disciplinas){
                System.out.println(d.getNome());
            }
        }
    }

    @Override 
    public String toString(){
        return "Professor{nome=" + getNome() + ", Especialidade=" + this.especialidade + "}";
    }

    public int getRegistro(){ return this.registro; }
    public String getEspecialidade(){ return this.especialidade; }
    public void setEspecialidade(String especialidade){ this.especialidade = especialidade; }
}
