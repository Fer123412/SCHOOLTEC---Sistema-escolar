package com.sistemaescolar;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

import com.sistemaescolar.exception.CadastroDuplicadoException;
import com.sistemaescolar.model.*;
import com.sistemaescolar.service.AlunoService;
import com.sistemaescolar.service.ProfessorService;


public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int op;
        List<Aluno> alunos = new ArrayList<>();
        List<Professor> profs = new ArrayList<>();
        List<Disciplina> disciplinas = new ArrayList<>();
        List<Turma> turmas = new ArrayList<>();
        List<Curso> cursos = new ArrayList<>();
        AlunoService alunoService = new AlunoService();
        ProfessorService professorService = new  ProfessorService();
    
        do{
            System.out.print("\n============================");
            System.out.print("\n=        SCHOOLTEC         =");
            System.out.print("\n============================");
            System.out.print("\n  ------- Cadastro -------  ");
            System.out.print("\n= [1]Cadastrar Aluno       =");
            System.out.print("\n= [2]Cadastrar Professor   =");
            System.out.print("\n= [3]Cadastrar disciplina  =");
            System.out.print("\n= [4]Cadastrar Turmas      =");
            System.out.print("\n= [5]Cadastrar Curso       =");
            System.out.print("\n  -------- Listas --------  ");
            System.out.print("\n= [6]Listar Alunos         =");
            System.out.print("\n= [7]Listar Professores    =");
            System.out.print("\n= [8]Listar Disciplinas    =");
            System.out.print("\n= [9]Listar Turmas         =");
            System.out.print("\n  --------- Buscar -------- ");
            System.out.print("\n= [10]Buscar Aluno         =");
            System.out.print("\n= [11]Buscar Professor     =");
            System.out.print("\n  ------   Gerenciar  ----- ");
            System.out.print("\n= [12]Editar cadastro      =");
            System.out.print("\n= [13]Remover cadastro     =");
            System.out.print("\n  --------- Acoes --------- ");
            System.out.print("\n= [14]Matricular aluno     =");
            System.out.print("\n= [15]Lancar nota          =");
            System.out.print("\n= [0]Sair                  =");
            System.out.print("\n============================");
            System.out.print("\n>");
            op = scan.nextInt();
            scan.nextLine(); // Consumir a quebra de linha pendente

            switch (op) {
                case 1:
                    try{
                        Aluno aluno = Aluno.cadastrarAluno(scan);
                        alunoService.cadastrar(aluno);
                        System.out.println("Cadastro feito!");
                    }catch (CadastroDuplicadoException | IllegalArgumentException e){
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 2:
                    try{
                        Professor prof = Professor.cadastrarProfessor(scan);
                        professorService.cadastrar(prof);
                        System.out.print("Cadastro feito");
                    }catch (CadastroDuplicadoException | IllegalArgumentException e){
                        System.out.println("Erro: " + e.getMessage());
                    }
                    
                    break;

                case 3:
                    Disciplina disciplina = Disciplina.cadastrarDisciplina(scan, profs);
                    System.out.print("Cadastro feitoo!");
                    disciplinas.add(disciplina);
                    break;

                case 4:
                    Turma turma = Turma.cadastrarTurmas(scan, alunos, disciplinas, profs);
                    System.out.print("Cadastro feitoo!");
                    turmas.add(turma);
                    break;
                
                case 5:
                    Curso curso = Curso.cadastrarCurso(scan, disciplinas);
                    if (curso != null) {
                        cursos.add(curso);
                        System.out.println("Cadastro feito!");
                    }
                    break;

                case 6:
                    System.out.print("\n================================");
                    System.out.print("\n             ALUNOS             ");
                    System.out.print("\n================================");
                    if(alunoService.listar().isEmpty()){
                        System.out.println("Nenhum aluno cadastrado!");
                    }else{
                        for(Aluno a : alunoService.listar()){
                            System.out.print(a);
                        }
                    }
                    break;
                case 7:
                    System.out.print("\n================================");
                    System.out.print("\n          PROFESSORES           ");
                    System.out.print("\n================================");
                    if(professorService.listar().isEmpty()){
                        System.out.print("Nenhum professor cadastrado!");
                    }else{
                        for(Professor p : professorService.listar()){
                            System.out.print(p);
                        }
                    }
                    break;
                
                case 8:
                    System.out.print("\n===============================");
                    System.out.print("\n          DISCIPLINA           ");
                    System.out.print("\n===============================");
                    if(disciplinas == null || disciplinas.isEmpty()){
                        System.out.print("\nNenhuma disciplina cadastrada!");
                    }else{
                        for(Disciplina d : disciplinas){
                            System.out.print("\n" + d.toString());
                        }
                    }
                    break;
                
                case 9:
                    System.out.print("\n===============================");
                    System.out.print("\n            TURMAS             ");
                    System.out.print("\n===============================");
                    if(turmas == null || turmas.isEmpty()){
                        System.out.print("\nNenhuma turma cadastrada!");
                    }else{
                        for(Turma t : turmas){
                            System.out.print("\n" + t.toString());
                        }
                    }
                    break;
                
                case 10:
                    System.out.print("\n===============================");
                    System.out.print("\n         BUSCAS(ALUNOS)        ");
                    System.out.print("\n===============================");
                    System.out.print("Nome (ou parte): ");
                    List<Aluno> achados = alunoService.buscarPorTrecho(scan.nextLine());
                    if(achados.isEmpty()){
                        System.out.print("nenhum aluno encontrado!");
                    }else{
                        achados.forEach(System.out::println);
                    }
                    break;
                case 11:
                    System.out.print("\n===============================");
                    System.out.print("\n      BUSCAS(PROFESSORES)      ");
                    System.out.print("\n===============================");
                    System.out.print("Nome (ou parte): ");
                    List<Professor> achadProfessors = professorService.buscarPorTrecho(scan.nextLine());
                    if(achadProfessors.isEmpty()){
                        System.out.print("nenhum aluno encontrado!");
                    }else{
                        achadProfessors.forEach(System.out::println);
                    }
                    break;
                case 0:
                    System.out.print("Sistema Encerrado...");
                    break;
                default:
                    System.out.print("\nOpcao invalida!");
                    break;
            }
    
    
        }while(op != 0);
    
        scan.close();
        
    }
}
