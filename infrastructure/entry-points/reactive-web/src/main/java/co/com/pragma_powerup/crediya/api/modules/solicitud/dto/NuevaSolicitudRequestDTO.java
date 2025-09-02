package co.com.pragma_powerup.crediya.api.modules.solicitud.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Nueva Solicitud")
public class NuevaSolicitudRequestDTO {

    @Schema(description = "Monto de la solicitud", example = "1500000.00")
    @NotNull(message = "El campo 'monto' no puede estar vacío y debe ser numérico.")
    @Positive(message = "El monto debe ser un valor positivo.")
    private BigDecimal monto;

    @Schema(description = "Plazo de la solicitud en dias", example = "365")
    @NotNull(message = "El campo 'plazo' no puede estar vacío y debe ser numérico.")
    @Positive(message = "El plazo debe ser un valor positivo.")
    private Short plazo;

    @Schema(description = "Email del solicitante", example = "ejemplo@ejemplo.com")
    @NotNull(message = "El campo 'email' no puede estar vacío y debe tener un formato válido.")
    @Email(message = "El campo 'email' debe tener un formato válido.")
    private String email;

    @Schema(description = "ID del estado de la solicitud", example = "1")
    @NotNull(message = "El campo 'estadoId' debe contener el id del estado y no puede estar vacío o nulo.")
    private Short estadoId;

    @Schema(description = "ID del tipo de prestamo", example = "1")
    @NotNull(message = "El campo 'tipoPrestamoId' debe contener el id del tipo de prestamo y no puede estar vacío o nulo.")
    private Short tipoPrestamoId;
}