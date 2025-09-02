package co.com.pragma_powerup.crediya.r2dbc.modules.solicitud.mapper;

import org.springframework.stereotype.Component;

import co.com.pragma_powerup.crediya.model.solicitud.Solicitud;
import co.com.pragma_powerup.crediya.r2dbc.modules.solicitud.entity.SolicitudEntity;

/**
 * Mapper to cast between Model and Entity
 */
@Component
public class SolicitudMapper {

    /**
     * Converts a Solicitud model to a SolicitudEntity.
     *
     * @param solicitud the Solicitud model to convert
     * @return the corresponding SolicitudEntity
     */
    public SolicitudEntity toEntity(Solicitud solicitud) {
        
        return SolicitudEntity.builder()
                .id(solicitud.getId())
                .monto(solicitud.getMonto())
                .plazo(solicitud.getPlazo())
                .email(solicitud.getEmail())
                .estadoId(solicitud.getEstadoId())
                .tipoPrestamoId(solicitud.getTipoPrestamoId())
                .build();
    }

    /**
     * Converts a SolicitudEntity to a Solicitud model.
     *
     * @param entity the SolicitudEntity to convert
     * @return the corresponding Solicitud model
     */
    public Solicitud toModel(SolicitudEntity entity) {
        return new Solicitud(
                entity.getId(),
                entity.getMonto(),
                entity.getPlazo(),
                entity.getEmail(),
                entity.getEstadoId(),
                entity.getTipoPrestamoId()
        );
    }
    
}
