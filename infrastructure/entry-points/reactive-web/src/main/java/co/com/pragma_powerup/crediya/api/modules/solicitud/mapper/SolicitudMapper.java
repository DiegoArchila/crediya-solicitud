package co.com.pragma_powerup.crediya.api.modules.solicitud.mapper;

import co.com.pragma_powerup.crediya.api.modules.solicitud.dto.NuevaSolicitudRequestDTO;
import co.com.pragma_powerup.crediya.api.modules.solicitud.dto.SolicitudResponseDTO;
import co.com.pragma_powerup.crediya.model.solicitud.Solicitud;

public class SolicitudMapper {
    
    public static Solicitud toDomain(NuevaSolicitudRequestDTO nuevaSolicitudRequestDTO) {
        
        return new Solicitud(

            null, // CAMPO ID (null para nueva solicitud)
            nuevaSolicitudRequestDTO.getMonto(), // CAMPO MONTO
            nuevaSolicitudRequestDTO.getPlazo(), // CAMPO PLAZO
            nuevaSolicitudRequestDTO.getEmail(), // CAMPO EMAIL
            nuevaSolicitudRequestDTO.getEstadoId(), // CAMPO ESTADO_ID
            nuevaSolicitudRequestDTO.getTipoPrestamoId() // CAMPO TIPO_PRESTAMO_ID
        );
    
    }

    public static SolicitudResponseDTO toDto(Solicitud solicitud) {
        return SolicitudResponseDTO.builder()
                .id(solicitud.getId())
                .monto(solicitud.getMonto())
                .plazo(solicitud.getPlazo())
                .email(solicitud.getEmail())
                .estadoId(solicitud.getEstadoId())
                .tipoPrestamoId(solicitud.getTipoPrestamoId())
                .build();
    }

}
