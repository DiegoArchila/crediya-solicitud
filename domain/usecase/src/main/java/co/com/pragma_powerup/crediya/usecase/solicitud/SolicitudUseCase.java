package co.com.pragma_powerup.crediya.usecase.solicitud;

import co.com.pragma_powerup.crediya.model.solicitud.gateways.SolicitudRepository;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.TipoPrestamo;

import javax.management.RuntimeErrorException;

import co.com.pragma_powerup.crediya.model.estado.Estado;
import co.com.pragma_powerup.crediya.model.estado.exception.EstadoException;
import co.com.pragma_powerup.crediya.model.estado.exception.enums.EstadoError;
import co.com.pragma_powerup.crediya.model.solicitud.Solicitud;
import co.com.pragma_powerup.crediya.model.solicitud.exception.SolicitudException;
import co.com.pragma_powerup.crediya.model.solicitud.exception.enums.SolicitudError;
import co.com.pragma_powerup.crediya.usecase.estado.EstadoUseCase;
import co.com.pragma_powerup.crediya.usecase.tipo_prestamo.TipoPrestamoUseCase;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class SolicitudUseCase {

    private final SolicitudRepository solicitudRepository;
    private final TipoPrestamoUseCase tipoPrestamoUseCase;
    private final EstadoUseCase estadoUseCase;

    public Mono<Void> save(Solicitud solicitud) {

        solicitud.validate();

    return tipoPrestamoUseCase.findById(solicitud.getTipoPrestamoId())
        .switchIfEmpty(Mono.error(new SolicitudException(SolicitudError.TIPO_PRESTAMO_NO_ENCONTRADO)))
        .flatMap(existingTipoPrestamo ->
            estadoUseCase.findByNombre("Pendiente por revision")
                .switchIfEmpty(Mono.error(new SolicitudException(SolicitudError.ESTADO_NO_ENCONTRADO)))
                .flatMap(estado -> {
                    solicitud.setEstadoId(estado.getId());
                    return solicitudRepository.save(solicitud);
                })
        );
    }

    public Flux<Solicitud> findAll() {
        return solicitudRepository.findAll();
    }

}
