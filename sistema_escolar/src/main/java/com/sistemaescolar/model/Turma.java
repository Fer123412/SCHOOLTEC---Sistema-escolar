package com.sistemaescolar.model;
import java.util.*;

public class Turma {
    private int codigo;
    private int ano;
    private Disciplina disciplina;
    private Professor professor;
    private List<Aluno> alunos;

    public Turma(int codigo, int ano, Disciplina disciplina, Professor professor) {
        this.codigo = codigo;
        this.ano = ano;
        this.disciplina = disciplina;
        this.professor = professor;
        this.alunos = new ArrayList<>();
    }
    
    public int getCodigo(){
        return codigo;
    }

    public int getAno(){
        return ano;
    }

    public Disciplina getDisciplina(){
        return disciplina;
    }

    public List<Aluno> getAluno(){ return alunos; }

    public void listarturma(){
        System.out.print("\nCodigo: " + codigo);
        System.out.print("\nAno: " + ano);
        System.out.print("\nDisciplina: " + disciplina.getNome());
        System.out.print("\nProfessor: " + professor.getNome());
        System.out.print("\nAlunos: " + alunos.size());
        System.out.print("\n============================");
    }

    public void adicionarAluno(Aluno aluno){
        alunos.add(aluno);
    }

    public void removerAluno(Aluno aluno){
        alunos.remove(aluno);
    }

    public static Turma cadastrarTurmas(Scanner scan, List<Aluno> alunos,List<Disciplina> disciplinas, List<Professor> professores){
        System.out.print("\n========================================");
        System.out.print("\n=           CADASTRAR TURMA            =");
        System.out.print("\n========================================");

        System.out.print("\nCodigo: ");
        int codigo = scan.nextInt();

        System.out.print("\nAno: ");
        int ano = scan.nextInt();
        scan.nextLine();

        System.out.print("\nDisciplina: ");
        String disciplina = scan.nextLine();
        Disciplina discencontrada = null;
        for(Disciplina d : disciplinas){
            if(d.getNome().equalsIgnoreCase(disciplina)){
                discencontrada = d;
                break;
            }
        }

        if(discencontrada == null){
            System.out.print("Disciplina nao existe!");
            return null;
        }

        
        Professor professorencontrado = null;
        while(professorencontrado == null){
            System.out.print("Professor: ");
            String professor = scan.nextLine();

            for(Professor p : professores){
                if(p.getNome().equalsIgnoreCase(professor)){
                    professorencontrado = p;
                    break;
                }
            }
            
            if(professorencontrado == null){
                System.out.println("Professor nao encontrado! Tente novamente.");
            }
        }
        
        
        Turma turma = new Turma(codigo, ano, discencontrada, professorencontrado);
        
        int quant = 3;
        int cad = 0;

        while(cad < quant){
            System.out.print("Aluno[" + (cad + 1) + "]: ");
            String aluno = scan.nextLine();
            
            Aluno alunoencontrado = null;
            for(Aluno a : alunos){
                if(a.getNome().equalsIgnoreCase(aluno)){
                    alunoencontrado = a;
                    break;
                }
            }

            if(alunoencontrado == null){
                System.out.print("Aluno nao encontrado! tente novamente.");
            }else if(turma.alunos.contains(alunoencontrado)){
                System.out.print("Aluno ja esta na turma");
            }else{
                turma.adicionarAluno(alunoencontrado);
                cad++;
            }
        }

        return turma;
    }

    @Override
    public String toString(){
        return "Turma[" + codigo + "," + ano + "," + alunos + "," + professor + "]";
    }

}
