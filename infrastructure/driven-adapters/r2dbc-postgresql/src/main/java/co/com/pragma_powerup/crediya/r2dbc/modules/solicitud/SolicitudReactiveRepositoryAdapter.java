package co.com.pragma_powerup.crediya.r2dbc.modules.solicitud;

import org.springframework.stereotype.Repository;

import co.com.pragma_powerup.crediya.model.solicitud.Solicitud;
import co.com.pragma_powerup.crediya.model.solicitud.gateways.SolicitudRepository;
import co.com.pragma_powerup.crediya.r2dbc.modules.solicitud.mapper.SolicitudMapper;
import lombok.AllArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;


@Repository
@AllArgsConstructor
public class SolicitudReactiveRepositoryAdapter implements SolicitudRepository {

    private final SolicitudReactiveRepository solicitudReactiveRepository;
    private final SolicitudMapper solicitudMapper;

    
    @Override
    public Mono<Void> save(Solicitud solicitud) {
        return solicitudReactiveRepository.save(solicitudMapper.toEntity(solicitud)).then();
    }

    @Override
    public Mono<Solicitud> findById(Short id) {
        return solicitudReactiveRepository.findById(id)
            .map(solicitudMapper::toModel);
    }

    @Override
    public Mono<Void> update(Solicitud solicitud) {
        return solicitudReactiveRepository.save(solicitudMapper.toEntity(solicitud)).then();
    }

    @Override
    public Flux<Solicitud> findAll() {
        return solicitudReactiveRepository.findAll()
            .map(solicitudMapper::toModel);
    }

    @Override
    public Flux<Solicitud> findAllByEmail(String email) {
        return solicitudReactiveRepository.findAllByEmail(email)
            .map(solicitudMapper::toModel);
    }

    @Override
    public Flux<Solicitud> findByEstadoId(Short estadoId) {
        return solicitudReactiveRepository.findByEstadoId(estadoId)
            .map(solicitudMapper::toModel);
    }

    @Override
    public Flux<Solicitud> findByTipoPrestamoId(Short tipoPrestamoId) {
        return solicitudReactiveRepository.findByTipoPrestamoId(tipoPrestamoId)
            .map(solicitudMapper::toModel);
    }

}
