package co.com.pragma_powerup.crediya.model.solicitud.gateways;

import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;
import co.com.pragma_powerup.crediya.model.solicitud.Solicitud;

public interface SolicitudRepository {

    Mono<Void> save(Solicitud solicitud);

    Mono<Solicitud> findById(Short id);

    Flux<Solicitud> findAllByEmail(String email);

    Flux<Solicitud> findByEstadoId(Short estadoId);

    Flux<Solicitud> findByTipoPrestamoId(Short tipoPrestamoId);

    Mono<Void> update(Solicitud solicitud);

    Flux<Solicitud> findAll();

}
