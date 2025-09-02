package co.com.pragma_powerup.crediya.api.modules.solicitud.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Schema(description = "Solicitud Respuesta")
public class SolicitudResponseDTO {

    @Schema(description = "ID de la solicitud", example = "1")
    private Integer id;

    @Schema(description = "Monto de la solicitud", example = "1500000.00")
    private BigDecimal monto;

    @Schema(description = "Plazo de la solicitud en dias", example = "365")
    private Short plazo;

    @Schema(description = "Email del solicitante", example = "ejemplo@ejemplo.com")
    private String email;

    @Schema(description = "ID del estado de la solicitud", example = "1")
    private Short estadoId;

    @Schema(description = "ID del tipo de prestamo", example = "1")
    private Short tipoPrestamoId;

}
