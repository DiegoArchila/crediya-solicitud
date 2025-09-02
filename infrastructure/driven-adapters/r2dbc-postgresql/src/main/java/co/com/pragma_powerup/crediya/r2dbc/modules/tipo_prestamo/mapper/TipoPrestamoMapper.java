package co.com.pragma_powerup.crediya.r2dbc.modules.tipo_prestamo.mapper;

import org.springframework.stereotype.Component;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.TipoPrestamo;
import co.com.pragma_powerup.crediya.r2dbc.modules.tipo_prestamo.entity.TipoPrestamoEntity;

/**
 * Mapper for converting between TipoPrestamo and TipoPrestamoEntity.
 */
@Component
public class TipoPrestamoMapper {

    /**
     * Converts a TipoPrestamo to a TipoPrestamoEntity.
     * @param tipoPrestamo
     * @return TipoPrestamoEntity
     */
    public TipoPrestamoEntity toEntity(TipoPrestamo tipoPrestamo) {
        return TipoPrestamoEntity.builder()
                .id(tipoPrestamo.getId())
                .nombre(tipoPrestamo.getNombre())
                .montoMinimo(tipoPrestamo.getMontoMinimo())
                .montoMaximo(tipoPrestamo.getMontoMaximo())
                .tasaInteres(tipoPrestamo.getTasaInteres())
                .validacionAutomatica(tipoPrestamo.getValidacionAutomatica())
                .build();
    }

    /**
     * Converts a TipoPrestamoEntity to a TipoPrestamo.
     * @param entity
     * @return TipoPrestamo
     */
    public TipoPrestamo toModel(TipoPrestamoEntity entity) {
        return new TipoPrestamo(
                entity.getId(),
                entity.getNombre(),
                entity.getMontoMinimo(),
                entity.getMontoMaximo(),
                entity.getTasaInteres(),
                entity.getValidacionAutomatica()
        );
    }
}
