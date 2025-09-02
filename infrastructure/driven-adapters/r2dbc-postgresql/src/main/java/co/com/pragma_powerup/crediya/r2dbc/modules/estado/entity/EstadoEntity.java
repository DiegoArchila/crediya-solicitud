package co.com.pragma_powerup.crediya.r2dbc.modules.estado.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table("estados")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EstadoEntity {

    @Id
    private Short id;
    private String nombre;
    private String descripcion;

}
