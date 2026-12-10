package com.sistemaescolar.model;
/* Classe abstrata que representa uma pessoa no sistema escolar e que será utilizada por outras classes */
public abstract class Pessoa {
    private String nome;
    private String cpf;
    private String dataNascimento;
    private String email;

    //Construtor padrao
    public Pessoa() {  }

    //Construtor personalizado
    public Pessoa(String nome, String cpf, String dataNascimento, String email){
        if(nome == null || nome.isEmpty()){
            throw new IllegalArgumentException("nome nao pode ser nulo ou vazio");
        }
        if(cpf == null || cpf.isEmpty()){
            throw new IllegalArgumentException("cpf nao pode ser nulo ou vazio");
        }

        this.nome = nome;
        this.cpf =  cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
    }

    //Metodos
    public void exibirInformacoes(){
        System.out.println("Nome:" + this.nome);
        System.out.println("CPF:" + this.cpf);
        System.out.println("Data de Nascimento:" + this.dataNascimento);
        System.out.println("Email:" + this.email);
    }

    //Getters e Setters

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        if(nome == null || nome.isEmpty()){
            throw new IllegalArgumentException("nome nao pode ser nulo ou vazio!");
        }
        this.nome = nome;
    }

    public String getCpf(){
        return this.cpf;
    }

    public void setCpf(String cpf){
        if(cpf == null || cpf.isEmpty()){
            throw new IllegalArgumentException("cpf nao pode ser nulo ou vazio!");
        }
        this.cpf = cpf;
    }

    public String getDataNascimento(){
        return this.dataNascimento;
    }

    public void setDataNascimento(String dataNascimento){
        if(dataNascimento == null || dataNascimento.isEmpty()){
            throw new IllegalArgumentException("data de nascimento nao pode ser nula ou vazia!");
        }
        this.dataNascimento = dataNascimento;
    }

    public String getEmail(){
        return this.email;
    }

    public void setEmail(String email){
        if(email == null || email.isEmpty()){
            throw new IllegalArgumentException("email nao pode ser nulo ou vazio!");
        }
        this.email = email;
    }

}
