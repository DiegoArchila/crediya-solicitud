package co.com.pragma_powerup.crediya.r2dbc.modules.solicitud.entity;

import java.math.BigDecimal;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table("solicitudes")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudEntity {

    @Id
    private Integer id;

    private BigDecimal monto;
    
    private Short plazo;
    
    private String email;

    @Column("id_estado")
    private Short estadoId;

    @Column("id_tipo_prestamo")
    private Short tipoPrestamoId;

    // Getters and Setters Lombok
}
