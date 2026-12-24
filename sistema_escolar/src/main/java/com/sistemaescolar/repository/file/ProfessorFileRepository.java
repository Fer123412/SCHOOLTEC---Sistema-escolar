package com.sistemaescolar.repository.file;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.sistemaescolar.model.Professor;
import com.sistemaescolar.repository.Repository;

public class ProfessorFileRepository implements Repository<Professor, String> {

    private static final String CABECALHO = "nome;cpf;email;registro;especialidade";

    private final Path arquivo;
    private final List<Professor> professores = new ArrayList<>();

    public ProfessorFileRepository(String caminho) {
        this.arquivo = Path.of(caminho);
        carregar();
    }

    @Override
    public void salvar(Professor professor) {
        professores.removeIf(p -> p.getCpf().equals(professor.getCpf())); // atualiza sem duplicar
        professores.add(professor);
        gravar();
    }

    @Override
    public Optional<Professor> buscarPorId(String cpf) {
        return professores.stream()
                .filter(p -> p.getCpf().equals(cpf))
                .findFirst();
    }

    @Override
    public List<Professor> listar() {
        return List.copyOf(professores);
    }

    @Override
    public void remover(String cpf) {
        professores.removeIf(p -> p.getCpf().equals(cpf));
        gravar();
    }

    // ---------- arquivo ----------
    private void carregar() {
        if (!Files.exists(arquivo)) return;   // primeira execucao

        try (var linhas = Files.lines(arquivo, StandardCharsets.UTF_8)) {
            linhas.skip(1)                    // pula o cabecalho
                  .filter(l -> !l.isBlank())
                  .map(this::paraProfessor)
                  .forEach(professores::add);
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao ler " + arquivo, e);
        }
    }

    private void gravar() {
        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Professor p : professores) {
            linhas.add(String.join(";",
                    limpar(p.getNome()),
                    p.getCpf(),
                    limpar(p.getEmail()),
                    String.valueOf(p.getRegistro()),
                    limpar(p.getEspecialidade())));
        }
        try {
            Path pasta = arquivo.getParent();
            if (pasta != null) Files.createDirectories(pasta);
            Files.write(arquivo, linhas, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao gravar " + arquivo, e);
        }
    }

    private Professor paraProfessor(String linha) {
        String[] c = linha.split(";", -1);    // -1 mantem campos vazios
        return new Professor(
            c[0],
            c[1],
            c[2],
            c[3],
            Integer.parseInt(c[4]),
            c[5]);
    }

    // evita que um ';' ou quebra de linha digitada quebre o CSV
    private String limpar(String texto) {
        return texto == null ? "" : texto.replace(";", ",").replace("\n", " ");
    }
}