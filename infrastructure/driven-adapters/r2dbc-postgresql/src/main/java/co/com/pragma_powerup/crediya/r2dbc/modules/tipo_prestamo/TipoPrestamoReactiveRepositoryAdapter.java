package co.com.pragma_powerup.crediya.r2dbc.modules.tipo_prestamo;

import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.TipoPrestamo;
import co.com.pragma_powerup.crediya.r2dbc.modules.tipo_prestamo.mapper.TipoPrestamoMapper;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Repository
public class TipoPrestamoReactiveRepositoryAdapter implements co.com.pragma_powerup.crediya.model.tipo_prestamo.gateways.TipoPrestamoRepository {

    private final TipoPrestamoReactiveRepository tipoPrestamoReactiveRepository;
    private final TipoPrestamoMapper tipoPrestamoMapper;

    @Override
    public Mono<TipoPrestamo> findById(Short id) {
        return tipoPrestamoReactiveRepository.findById(id)
                .map(tipoPrestamoMapper::toModel);
    }

    @Override
    public Mono<TipoPrestamo> findByNombre(String nombre) {
        return tipoPrestamoReactiveRepository.findByNombre(nombre)
                .map(tipoPrestamoMapper::toModel);
    }

}