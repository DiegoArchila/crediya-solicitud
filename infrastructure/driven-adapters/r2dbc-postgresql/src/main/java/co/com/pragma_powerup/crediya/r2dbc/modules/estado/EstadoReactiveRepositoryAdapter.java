package co.com.pragma_powerup.crediya.r2dbc.modules.estado;

import org.springframework.stereotype.Repository;

import co.com.pragma_powerup.crediya.model.estado.Estado;
import co.com.pragma_powerup.crediya.model.estado.gateways.EstadoRepository;
import co.com.pragma_powerup.crediya.r2dbc.modules.estado.mapper.EstadoMapper;
import lombok.AllArgsConstructor;
import reactor.core.publisher.Mono;

@Repository
@AllArgsConstructor
public class EstadoReactiveRepositoryAdapter implements EstadoRepository {

    private final EstadoReactiveRepository estadoReactiveRepository;
    private final EstadoMapper estadoMapper;

    @Override
    public Mono<Estado> findByNombre(String nombre) {
        return estadoReactiveRepository.findByNombre(nombre)
                .map(estadoMapper::toDomain);
    }

    @Override
    public Mono<Estado> findById(Short id) {
        return estadoReactiveRepository.findById(id)
                .map(estadoMapper::toDomain);
    }

}
