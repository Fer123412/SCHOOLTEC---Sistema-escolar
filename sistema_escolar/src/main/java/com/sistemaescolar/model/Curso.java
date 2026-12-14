package com.sistemaescolar.model;
import java.util.*;

public class Curso {
    private String curso;
    private int duracao;
    private List<Disciplina> disciplina;

    public Curso(String curso, int duracao, List<Disciplina> disciplina){
        this.curso = curso;
        this.duracao = duracao;
        this.disciplina = new ArrayList<>();
    }

   public static Curso cadastrarCurso(Scanner sc, List<Disciplina> disciplinas) {
        System.out.print("\n==============================");
        System.out.print("\n=      CADASTRAR CURSO       =");
        System.out.print("\n==============================");

        int quant = 3;
        if (disciplinas.size() < quant) {
            System.out.println("\nCadastre pelo menos " + quant + " disciplinas antes.");
            return null;
        }

        System.out.print("\nCurso: ");
        String nomeCurso = sc.nextLine();

        System.out.print("Duracao (semestres): ");
        int duracao = sc.nextInt();
        sc.nextLine();

        List<Disciplina> disciplinasDoCurso = new ArrayList<>();
        int cad = 0;

        while (cad < quant) {
            System.out.print("Disciplina[" + (cad + 1) + "]: ");
            String nomeDisciplina = sc.nextLine();

            Disciplina encontrada = null;
            for (Disciplina d : disciplinas) {
                if (d.getNome().equalsIgnoreCase(nomeDisciplina)) {
                    encontrada = d;
                    break;
                }
            }

            if (encontrada == null) {
                System.out.println("Disciplina nao encontrada! Tente novamente.");
            } else if (disciplinasDoCurso.contains(encontrada)) {
                System.out.println("Disciplina ja esta no curso!");
            } else {
                disciplinasDoCurso.add(encontrada);
                cad++;
            }
        }

        return new Curso(nomeCurso, duracao, disciplinasDoCurso);
    }

    public String toString(){
        return "Curso[" + curso + ", " + duracao + ", " + disciplina + "]";
    }

}
