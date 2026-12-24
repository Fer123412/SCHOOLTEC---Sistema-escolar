package com.sistemaescolar.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID>{
    void salvar(T entidade);
    Optional<T> buscarPorId(ID id);
    List<T> listar();
    void remover(ID id);
}
