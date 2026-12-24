package com.sistemaescolar.service;

import java.util.List;
import java.util.Optional;

import com.sistemaescolar.exception.AlunoNaoEncontradoException;
import com.sistemaescolar.exception.CadastroDuplicadoException;
import com.sistemaescolar.model.Aluno;
import com.sistemaescolar.repository.Repository;

public class AlunoService {

    private final Repository<Aluno, String> repository;

    public AlunoService(Repository<Aluno, String> repository) {
        this.repository = repository;
    }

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
        repository.salvar(aluno);
    }

    // ---------- READ ----------
    public List<Aluno> listar() {
        return repository.listar();
    }

    public Optional<Aluno> buscarPorCpf(String cpf) {
        return repository.buscarPorId(cpf);   // o id do repositorio e o CPF
    }

    public Optional<Aluno> buscarPorMatricula(int matricula) {
        return repository.listar().stream()
                .filter(a -> a.getMatricula() == matricula)
                .findFirst();
    }

    public Optional<Aluno> buscarPorNome(String nome) {
        return repository.listar().stream()
                .filter(a -> a.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }

    public List<Aluno> buscarPorTrecho(String trecho) {
        String busca = trecho.toLowerCase();
        return repository.listar().stream()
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
        repository.salvar(aluno);   // grava a alteracao no arquivo
    }

    // ---------- DELETE ----------
    public void remover(String cpf) {
        if (buscarPorCpf(cpf).isEmpty()) {
            throw new AlunoNaoEncontradoException("Aluno nao encontrado: " + cpf);
        }
        repository.remover(cpf);
    }

    // ---------- EXTRAS ----------
    public int total() {
        return repository.listar().size();
    }
}