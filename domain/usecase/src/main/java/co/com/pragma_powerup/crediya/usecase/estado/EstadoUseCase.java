package co.com.pragma_powerup.crediya.usecase.estado;

import co.com.pragma_powerup.crediya.model.estado.Estado;
import co.com.pragma_powerup.crediya.model.estado.exception.EstadoException;
import co.com.pragma_powerup.crediya.model.estado.exception.enums.EstadoError;
import co.com.pragma_powerup.crediya.model.estado.gateways.EstadoRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
@RequiredArgsConstructor
public class EstadoUseCase {

    private final EstadoRepository estadoRepository;

    public Mono<Estado> findByNombre(String nombre) {

        return estadoRepository.findByNombre(nombre)
                .switchIfEmpty(Mono.error(new EstadoException(EstadoError.ESTADO_NO_ENCONTRADO)));
    }

    public Mono<Estado> findById(Short id) {

        return estadoRepository.findById(id)
                .switchIfEmpty(Mono.error(new EstadoException(EstadoError.ESTADO_NO_ENCONTRADO)));
    }

}
