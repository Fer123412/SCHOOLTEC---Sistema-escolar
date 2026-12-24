
package com.sistemaescolar;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

import com.sistemaescolar.exception.*;
import com.sistemaescolar.model.*;
import com.sistemaescolar.repository.Repository;
import com.sistemaescolar.repository.file.AlunoFileRepository;
import com.sistemaescolar.repository.file.ProfessorFileRepository;
import com.sistemaescolar.service.*;


public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int op;

        Repository<Aluno, String> alunos;
        Repository<Professor, String> profs;
        List<Disciplina> disciplinas = new ArrayList<>();
        List<Turma> turmas = new ArrayList<>();
        List<Curso> cursos = new ArrayList<>();

        AlunoService alunoService = new AlunoService(new AlunoFileRepository("dados/alunos.csv"));
        ProfessorService professorService = new  ProfessorService(new ProfessorFileRepository("dados/professoresdados.csv"));
        MatriculaService matriculaService = new MatriculaService();
        NotaService notaService = new NotaService(matriculaService);
    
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
            System.out.print("\n  ------- Gerenciar ------- ");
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
                    Disciplina disciplina = Disciplina.cadastrarDisciplina(scan, professorService.listar());
                    System.out.print("Cadastro feitoo!");
                    disciplinas.add(disciplina);
                    break;

                case 4:
                    Turma turma = Turma.cadastrarTurmas(scan, alunoService.listar(), disciplinas, professorService.listar());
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
                        System.out.println("\nNenhum aluno cadastrado!");
                    }else{
                        for(Aluno a : alunoService.listar()){
                            System.out.print("\n" + a);
                        }
                    }
                    break;
                case 7:
                    System.out.print("\n================================");
                    System.out.print("\n          PROFESSORES           ");
                    System.out.print("\n================================");
                    if(professorService.listar().isEmpty()){
                        System.out.print("\nNenhum professor cadastrado!");
                    }else{
                        for(Professor p : professorService.listar()){
                            System.out.print("\n" + p);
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
                case 12:
                    editarCadastro(scan, alunoService, professorService);
                    break;
                case 13:
                    removerCadastro(scan, alunoService, professorService);
                    break;
                case 14:
                    matricularAluno(scan, alunoService, turmas, matriculaService);
                    break;
                case 15:
                    lancarNota(scan, alunoService, disciplinas, notaService);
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

    private static void editarCadastro(Scanner sc, AlunoService alunoService, ProfessorService professorService){
        System.out.print("\n[1]Aluno [2]Professor [0]Voltar");
        System.out.print("\n>");
        int tipo = sc.nextInt();
        sc.nextLine();

        if(tipo == 0){ return; }

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        if(tipo == 1){
            var aluno = alunoService.buscarPorCpf(cpf);
            if(aluno.isEmpty()){
                System.out.print("Aluno nao encontrado!");
                return;
            }
            System.out.println("\nAtual: \n" + aluno.get());
        }else if(tipo == 2){
            var prof = professorService.buscarPorCpf(cpf);
            if(prof.isEmpty()){
                System.out.print("Professor nao encontrado!");
                return ;
            }
            System.out.println("\nAtual: \n" + prof.get());
        }else{
            System.out.print("Opcao invalida!");
            return ;
        }

        System.out.print("Novo nome(Enter para manter): ");
        String nome = sc.nextLine();
        System.out.print("Novo email(Enter para manter): ");
        String email = sc.nextLine();

        try{
            if(tipo == 1){
                alunoService.editar(cpf, nome, email);
            }else{
                System.out.print("Nova especialidade: ");
                String esp = sc.nextLine();
                professorService.editar(cpf, nome, email, esp);
            }
            System.out.println("Cadastro atualizado!");
        } catch(ProfessorNaoEncontradoException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void removerCadastro(Scanner sc, AlunoService alunoService, ProfessorService professorService){
        System.out.print("\n[1]Aluno [2]Professor [0]Voltar");
        int tipo = sc.nextInt();
        sc.nextLine();

        if(tipo == 0){
            return ;
        }

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        try{
            if(tipo == 1){
                alunoService.remover(cpf);
            }else if(tipo == 2){
                professorService.remover(cpf);
            }else {
                System.out.println("Opcao invalida!");
                return ;
            }
            System.out.print("Cadastro removido!");
        }catch (AlunoNaoEncontradoException | ProfessorNaoEncontradoException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void matricularAluno(Scanner sc, AlunoService alunoService, List<Turma> turmas, MatriculaService matriculaService){
        System.out.print("CPF: ");
        var aluno = alunoService.buscarPorCpf(sc.nextLine());
        if(aluno.isEmpty()){
            System.out.println("Aluno nao encontrado!");
            return ;
        }

        System.out.print("Codigo: ");
        int codigo = sc.nextInt();
        var turma = turmas.stream().filter(t -> t.getCodigo() == codigo).findFirst();
        if(turma.isEmpty()){
            System.out.print("Turma nao encontrada!");
            return ;
        }

        try{
            matriculaService.matricular(aluno.get(), turma.get());
            System.out.print("Matricula realizada! ");
        }catch (MatriculaDuplicadaException e){
            System.out.print("Erro: " + e.getMessage());
        }

    }

    private static void lancarNota(Scanner scan, AlunoService alunoService,List<Disciplina> disciplinas, NotaService notaService) {
        System.out.print("CPF do aluno: ");
        var aluno = alunoService.buscarPorCpf(scan.nextLine());
        if (aluno.isEmpty()) { System.out.println("Aluno nao encontrado!"); return; }

        System.out.print("Disciplina: ");
        String nomeDisc = scan.nextLine();
        var disc = disciplinas.stream()
                .filter(d -> d.getNome().equalsIgnoreCase(nomeDisc)).findFirst();
        if (disc.isEmpty()) { System.out.println("Disciplina nao encontrada!"); return; }

        System.out.print("Tipo (P1, P2, Trabalho...): ");
        String tipo = scan.nextLine();

        double valor;
        try {
            System.out.print("Nota (0 a 10): ");
            valor = Double.parseDouble(scan.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Valor invalido!");
            return;
        }

        try {
            notaService.lancar(aluno.get(), disc.get(), valor, tipo);
            double media = notaService.calcularMedia(aluno.get(), disc.get());
            System.out.printf("Nota lancada! Media atual: %.1f (%s)%n", media, notaService.calcularSituacao(aluno.get(), disc.get()));
        } catch (NotaInvalidaException | MatriculadNaoencontradaException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
