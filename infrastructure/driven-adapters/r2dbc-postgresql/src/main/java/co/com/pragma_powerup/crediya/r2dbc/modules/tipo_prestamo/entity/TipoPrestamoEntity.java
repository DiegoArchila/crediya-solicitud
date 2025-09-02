package co.com.pragma_powerup.crediya.r2dbc.modules.tipo_prestamo.entity;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table("tipos_prestamo")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TipoPrestamoEntity {
    
    @Id
    private Short id;

    private String nombre;
    
    private String descripcion;
    
    @Column("tasa_interes")
    private BigDecimal tasaInteres;
    
    @Column("monto_minimo")
    private BigDecimal montoMinimo;
    
    @Column("monto_maximo")
    private BigDecimal montoMaximo;
    
    @Column("validacion_automatica")
    private Boolean validacionAutomatica;
    
}
