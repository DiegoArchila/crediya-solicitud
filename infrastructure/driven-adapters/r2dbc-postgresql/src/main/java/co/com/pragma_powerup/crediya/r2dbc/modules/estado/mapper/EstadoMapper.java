package co.com.pragma_powerup.crediya.r2dbc.modules.estado.mapper;

import org.springframework.stereotype.Component;

import co.com.pragma_powerup.crediya.model.estado.Estado;
import co.com.pragma_powerup.crediya.r2dbc.modules.estado.entity.EstadoEntity;

/**
 * Mapper for converting between Estado and EstadoEntity.
 */
@Component
public class EstadoMapper {

    /**
     * Converts an EstadoEntity to its corresponding Estado domain object.
     * @param entity the EstadoEntity to convert
     * @return Estado
     */
    public Estado toDomain(EstadoEntity entity) {
        return new Estado(
            entity.getId(),
            entity.getNombre(),
            entity.getDescripcion()
        );
    }

    /**
     * Converts an Estado domain object to its corresponding EstadoEntity.
     * @param domain the Estado domain object to convert
     * @return EstadoEntity
     */
    public EstadoEntity toEntity(Estado domain) {
        return EstadoEntity.builder()
                .id(domain.getId())
                .nombre(domain.getNombre())
                .descripcion(domain.getDescripcion())
                .build();
    }

}