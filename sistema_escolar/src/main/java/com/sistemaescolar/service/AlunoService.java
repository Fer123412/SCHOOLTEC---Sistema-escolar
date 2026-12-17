package com.sistemaescolar.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.sistemaescolar.exception.AlunoNaoEncontradoException;
import com.sistemaescolar.exception.CadastroDuplicadoException;
import com.sistemaescolar.model.Aluno;

public class AlunoService {

    private final List<Aluno> alunos = new ArrayList<>();

    // ---------- CREATE ----------
    public void cadastrar(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno nao pode ser nulo.");
        }
        if (aluno.getNome() == null || aluno.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome e obrigatorio.");
        }
        if (buscarPorCpf(aluno.getCpf()).isPresent()) {
            throw new CadastroDuplicadoException(
                "Ja existe aluno com o CPF " + aluno.getCpf());
        }
        if (buscarPorMatricula(aluno.getMatricula()).isPresent()) {
            throw new CadastroDuplicadoException(
                "Ja existe aluno com a matricula " + aluno.getMatricula());
        }
        alunos.add(aluno);
    }

    // ---------- READ ----------
    public List<Aluno> listar() {
        // copia nao modificavel: ninguem altera a lista de fora
        return Collections.unmodifiableList(alunos);
    }

    public Optional<Aluno> buscarPorCpf(String cpf) {
        return alunos.stream()
                .filter(a -> a.getCpf().equals(cpf))
                .findFirst();
    }

    public Optional<Aluno> buscarPorMatricula(int matricula) {
        return alunos.stream()
                .filter(a -> a.getMatricula() == matricula)
                .findFirst();
    }

    public Optional<Aluno> buscarPorNome(String nome) {
        return alunos.stream()
                .filter(a -> a.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }

    public List<Aluno> buscarPorTrecho(String trecho) {
        String busca = trecho.toLowerCase();
        return alunos.stream()
                .filter(a -> a.getNome().toLowerCase().contains(busca))
                .toList();
    }

    // ---------- UPDATE ----------
    public void editar(String cpf, String novoNome, String novoEmail) {
        Aluno aluno = buscarPorCpf(cpf).orElseThrow(() ->
            new AlunoNaoEncontradoException("Aluno nao encontrado: " + cpf));

        if (novoNome != null && !novoNome.isBlank()) {
            aluno.setNome(novoNome);
        }
        if (novoEmail != null && !novoEmail.isBlank()) {
            aluno.setEmail(novoEmail);
        }
    }

    // ---------- DELETE ----------
    public void remover(String cpf) {
        Aluno aluno = buscarPorCpf(cpf).orElseThrow(() ->
            new AlunoNaoEncontradoException("Aluno nao encontrado: " + cpf));
        alunos.remove(aluno);
    }

    // ---------- EXTRAS ----------
    public int total() {
        return alunos.size();
    }
}