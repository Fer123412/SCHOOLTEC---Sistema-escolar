package com.sistemaescolar.repository.file;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.sistemaescolar.model.Aluno;
import com.sistemaescolar.repository.Repository;

import java.util.stream.Collectors;

public class AlunoFileRepository implements Repository<Aluno, String> {

    private final Path arquivo;
    private final List<Aluno> alunos = new ArrayList<>();

    public AlunoFileRepository(String caminho) {
        this.arquivo = Path.of(caminho);
        carregar();
    }

    @Override
    public void salvar(Aluno aluno) {
        remover(aluno.getCpf());        // evita duplicar ao atualizar
        alunos.add(aluno);
        gravar();
    }

    @Override
    public Optional<Aluno> buscarPorId(String cpf) {
        return alunos.stream()
                .filter(a -> a.getCpf().equals(cpf))
                .findFirst();
    }

    @Override
    public List<Aluno> listar() {
        return List.copyOf(alunos);
    }

    @Override
    public void remover(String cpf) {
        alunos.removeIf(a -> a.getCpf().equals(cpf));
        gravar();
    }

    // ---------- arquivo ----------
    private void carregar() {
        if (!Files.exists(arquivo)) return;   // primeira execucao

        try (var linhas = Files.lines(arquivo, StandardCharsets.UTF_8)) {
            linhas.skip(1)
            .filter(l -> !l.isBlank())
            .forEach(l -> {
                try {
                    alunos.add(paraAluno(l));
                } catch (RuntimeException e) {
                    System.out.println("Linha ignorada: [" + l + "] -> " + e.getMessage());
                }
            });
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao ler " + arquivo, e);
        }
    }

    private static final String CABECALHO =
        "nome;cpf;dataNascimento;email;matricula;curso;notas";

    private void gravar() {
        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);

        for (Aluno a : alunos) {
            String notas = a.getNotas().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining("|"));

            linhas.add(String.join(";",
                    limpar(a.getNome()),
                    a.getCpf(),
                    limpar(a.getDataNascimento()),
                    limpar(a.getEmail()),
                    String.valueOf(a.getMatricula()),
                    limpar(a.getCurso()),
                    notas));
        }

        try {
            Path pasta = arquivo.getParent();
            if (pasta != null) Files.createDirectories(pasta);
            Files.write(arquivo, linhas, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao gravar " + arquivo, e);
        }
    }

    private String limpar(String texto) {
        return texto == null ? "" : texto.replace(";", ",").replace("\n", " ");
    }

    private Aluno paraAluno(String linha) {
    String[] c = linha.split(";", -1);
    // esperado: nome;cpf;dataNascimento;email;matricula;curso;notas
    if (c.length < 6) {
        throw new IllegalArgumentException(
            "Linha com " + c.length + " colunas (esperado 7): " + linha);
    }

    List<Double> notas = new ArrayList<>();
    if (c.length > 6 && !c[6].isBlank()) {
        for (String n : c[6].split("\\|")) {
            notas.add(Double.parseDouble(n.trim()));
        }
    }

    return new Aluno(
            c[0].trim(),
            c[1].trim(),
            c[2].trim(),
            c[3].trim(),
            Integer.parseInt(c[4].trim()),   // matricula
            c[5].trim(),                     // curso
            notas);
    }
}