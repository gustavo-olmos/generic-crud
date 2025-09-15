package com.generic.crud.factory;

import com.generic.crud.mapper.GenericMapper;

/**
 * Fábrica abstrata para criação objetos genéricos.
 * <p>
 *     Essa classe tem como objetivo evitar código boilerplate ao fornecer uma maneira
 *     padronizada de instanciar objetos com base em classes e parâmetros.
 * </p>
 */
public abstract class GenericFactory
{
    /**
     * Construtor privado para evitar instanciação. Essa classe deve ser usada apenas
     * via métodos de fábrica.
     */
    private GenericFactory() { }

    /**
     * Cria uma instância genérica de {@link GenericMapper} para os tipos fornecidos.
     *
     * @param dtoClass a classe do DTO
     * @param entityClass a classe da entidade
     * @param <T> o tipo do DTO
     * @param <S> o tipo da entidade
     * @return uma instância anônima de {@code GenericMapper<T, S>}
     */
    public static <T, S> GenericMapper<T, S> createGenericMapper( Class<T> dtoClass, Class<S> entityClass )
    {
        return new GenericMapper<T, S>( dtoClass, entityClass ) { };
    }
}
