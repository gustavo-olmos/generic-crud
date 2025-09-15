package com.generic.crud.controller;

import com.generic.crud.service.GenericService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Classe abstrata que define um controlador genérico para operações CRUD.
 * <p>
 *     Faz uso de um serviço {@code GenericService} para manipular entidades
 *     do tipo genérico {@code T}. Ela expõe endpoints REST já implementados.
 *     No entanto, é possível sobrescrevê-los numa classe concreta.
 * </p>
 *
 * @param <T> DTO manipulado pelo controlador
 * @param <S> Service que estende GenericService<T>
 */
public abstract class GenericController<T, S extends GenericService<T>>
{
    protected S service;

    public void initializeService( S service )
    {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Realiza um novo cadastro")
    public ResponseEntity<T> create( @RequestBody T dto )
    {
        return ResponseEntity.ok( service.create( dto ) );
    }

    @GetMapping
    @Operation(summary = "Retorna todos os registros")
    public ResponseEntity<List<T>> getAll( )
    {
        return ResponseEntity.ok( service.findAll( ) );
    }

    @GetMapping("/{id}")
    @Operation(summary = "Retorna um registro pelo id")
    public ResponseEntity<T> getById( @PathVariable Long id )
    {
        return ResponseEntity.ok( service.findById( id ) );
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um registro existente")
    public ResponseEntity<T> update( @PathVariable Long id, @RequestBody T dto )
    {
        return ResponseEntity.ok( service.update( id, dto ) );
    }

    @DeleteMapping("/{id}")
    @Operation(hidden = true)
    public ResponseEntity<Void> delete( @PathVariable Long id )
    {
        return ResponseEntity.ok( service.delete( id ) );
    }
}
