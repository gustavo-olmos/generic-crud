package com.generic.crud.mapper;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;

/**
 * Classe abstrata e genérica responsável pelo mapeamento entre DTOs e entidades,
 * utilizando a biblioteca ModelMapper.
 *
 * <p>Para utilizá-la, instancie ou injete esta classe conforme a necessidade.</p>
 * <p>
 *     <b>Observação:</b>
 *     Esta implementação não permite customizações específicas de mapeamento.
 * </p>
 *
 * @param <T> o tipo da classe DTO
 * @param <S> o tipo da classe Entidade
 */
public abstract class GenericMapper<T, S>
{
    private final Class<T> dtoClass;
    private final Class<S> entityClass;

    protected final ModelMapper mapper = new ModelMapper( );

    protected GenericMapper( Class<T> dtoClass, Class<S> entityClass )
    {
        this.dtoClass = dtoClass;
        this.entityClass = entityClass;
    }

    public T toDto( S entity )
    {
        mapper.getConfiguration( ).setMatchingStrategy( MatchingStrategies.STRICT );
        return mapper.map( entity, dtoClass );
    }

    public S toEntity( T dto )
    {
        mapper.getConfiguration( ).setMatchingStrategy( MatchingStrategies.STRICT );
        return mapper.map( dto, entityClass);
    }

    public S updateEntity( T dto, S entity )
    {
        mapper.getConfiguration( ).setMatchingStrategy( MatchingStrategies.STRICT );
        mapper.map( dto, entity );
        return entity;
    }
}