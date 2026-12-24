package com.sistemaescolar.service;

import java.util.List;
import java.util.Optional;

import com.sistemaescolar.exception.CadastroDuplicadoException;
import com.sistemaescolar.exception.ProfessorNaoEncontradoException;
import com.sistemaescolar.model.Professor;
import com.sistemaescolar.repository.Repository;

public class ProfessorService {

    private final Repository<Professor, String> repository;

    public ProfessorService(Repository<Professor, String> repository) {
        this.repository = repository;
    }

    // ---------- CREATE ----------
    public void cadastrar(Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("Professor nao pode ser nulo.");
        }
        if (professor.getNome() == null || professor.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome e obrigatorio.");
        }
        if (buscarPorCpf(professor.getCpf()).isPresent()) {
            throw new CadastroDuplicadoException(
                "Ja existe professor com o CPF " + professor.getCpf());
        }
        if (buscarPorRegistro(professor.getRegistro()).isPresent()) {
            throw new CadastroDuplicadoException(
                "Ja existe professor com o registro " + professor.getRegistro());
        }
        repository.salvar(professor);
    }

    // ---------- READ ----------
    public List<Professor> listar() {
        return repository.listar();
    }

    public Optional<Professor> buscarPorCpf(String cpf) {
        return repository.buscarPorId(cpf);   // o id do repositorio e o CPF
    }

    public Optional<Professor> buscarPorRegistro(int registro) {
        return repository.listar().stream()
                .filter(p -> p.getRegistro() == registro)
                .findFirst();
    }

    public Optional<Professor> buscarPorNome(String nome) {
        return repository.listar().stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }

    public List<Professor> buscarPorTrecho(String trecho) {
        String busca = trecho.toLowerCase();
        return repository.listar().stream()
                .filter(p -> p.getNome().toLowerCase().contains(busca))
                .toList();
    }

    public List<Professor> buscarPorEspecialidade(String especialidade) {
        return repository.listar().stream()
                .filter(p -> p.getEspecialidade() != null
                          && p.getEspecialidade().equalsIgnoreCase(especialidade))
                .toList();
    }

    // ---------- UPDATE ----------
    public void editar(String cpf, String novoNome, String novoEmail,
                       String novaEspecialidade) {
        Professor prof = buscarPorCpf(cpf).orElseThrow(() ->
            new ProfessorNaoEncontradoException("Professor nao encontrado: " + cpf));

        if (novoNome != null && !novoNome.isBlank()) {
            prof.setNome(novoNome);
        }
        if (novoEmail != null && !novoEmail.isBlank()) {
            prof.setEmail(novoEmail);
        }
        if (novaEspecialidade != null && !novaEspecialidade.isBlank()) {
            prof.setEspecialidade(novaEspecialidade);
        }
        repository.salvar(prof);   // grava a alteracao no arquivo
    }

    // ---------- DELETE ----------
    public void remover(String cpf) {
        if (buscarPorCpf(cpf).isEmpty()) {
            throw new ProfessorNaoEncontradoException("Professor nao encontrado: " + cpf);
        }
        repository.remover(cpf);
    }

    // ---------- EXTRAS ----------
    public int total() {
        return repository.listar().size();
    }
}