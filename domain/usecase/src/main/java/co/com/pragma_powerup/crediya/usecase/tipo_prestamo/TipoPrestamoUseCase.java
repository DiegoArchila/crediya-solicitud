package co.com.pragma_powerup.crediya.usecase.tipo_prestamo;

import co.com.pragma_powerup.crediya.model.tipo_prestamo.TipoPrestamo;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.exception.TipoPrestamoException;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.exception.enums.TipoPrestamoError;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.gateways.TipoPrestamoRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class TipoPrestamoUseCase {

    private final TipoPrestamoRepository tipoPrestamoRepository;

    public Mono<TipoPrestamo> findById(Short id) {
        return tipoPrestamoRepository.findById(id)
                .switchIfEmpty(Mono.error(new TipoPrestamoException(TipoPrestamoError.TIPO_PRESTAMO_NO_ENCONTRADO)));
    }

    public Mono<TipoPrestamo> findByNombre(String nombre) {
        return tipoPrestamoRepository.findByNombre(nombre)
                .switchIfEmpty(Mono.error(new TipoPrestamoException(TipoPrestamoError.TIPO_PRESTAMO_NO_ENCONTRADO)));
    }
}