package co.com.pragma_powerup.crediya.r2dbc.modules.solicitud;

import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import co.com.pragma_powerup.crediya.r2dbc.modules.solicitud.entity.SolicitudEntity;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface SolicitudReactiveRepository
        extends ReactiveCrudRepository<SolicitudEntity, Integer>, ReactiveQueryByExampleExecutor<SolicitudEntity> {

    Flux<SolicitudEntity> findAllByEmail(String email);

    Flux<SolicitudEntity> findByEstadoId(Short estadoId);

    Flux<SolicitudEntity> findByTipoPrestamoId(Short tipoPrestamoId);

    Mono<SolicitudEntity> findById(Short id);

}
