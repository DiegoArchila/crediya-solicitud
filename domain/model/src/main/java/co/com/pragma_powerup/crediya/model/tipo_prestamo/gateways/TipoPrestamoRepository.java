package co.com.pragma_powerup.crediya.model.tipo_prestamo.gateways;

import co.com.pragma_powerup.crediya.model.tipo_prestamo.TipoPrestamo;
import reactor.core.publisher.Mono;

public interface TipoPrestamoRepository {

    Mono<TipoPrestamo> findById(Short id);
    Mono<TipoPrestamo> findByNombre(String nombre);

}
