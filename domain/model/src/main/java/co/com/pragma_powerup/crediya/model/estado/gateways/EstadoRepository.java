package co.com.pragma_powerup.crediya.model.estado.gateways;

import co.com.pragma_powerup.crediya.model.estado.Estado;
import reactor.core.publisher.Mono;

public interface EstadoRepository {

    Mono<Estado> findById(Short id);

    Mono<Estado> findByNombre(String nombre);

}
