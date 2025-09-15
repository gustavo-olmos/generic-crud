package com.generic.crud.service;

import java.util.List;

/**
 * Classe abstrata que define um template para serviços CRUD genéricos.
 * <p>
 * Esta classe fornece métodos básicos para operações de CRUD em {@code T}.
 * As implementações concretas que devem fornecer a lógica e validações
 * específicas para cada operação.
 *
 * @param <T> DTO manipulado pelas operações CRUD
 */
public abstract class GenericService<T> {

    public T create(T dto) {
        throw new UnsupportedOperationException("Operação não Implementada");
    }

    public List<T> findAll() {
        throw new UnsupportedOperationException("Operação não Implementada");
    }

    public T findById(Long id) {
        throw new UnsupportedOperationException("Operação não Implementada");
    }

    public T update(Long id, T dto) {
        throw new UnsupportedOperationException("Operação não Implementada");
    }

    public Void delete(Long id) {
        throw new UnsupportedOperationException("Operação não Implementada");
    }

    protected void validate(T dto) {
        throw new UnsupportedOperationException("Operação não Implementada");
    }
}