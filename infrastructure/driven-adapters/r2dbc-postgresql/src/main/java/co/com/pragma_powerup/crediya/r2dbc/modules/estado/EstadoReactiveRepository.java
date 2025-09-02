package co.com.pragma_powerup.crediya.r2dbc.modules.estado;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import co.com.pragma_powerup.crediya.r2dbc.modules.estado.entity.EstadoEntity;
import reactor.core.publisher.Mono;

public interface EstadoReactiveRepository extends ReactiveCrudRepository<EstadoEntity, Short>, ReactiveQueryByExampleExecutor<EstadoEntity> {

    @Query("SELECT * FROM estados WHERE LOWER(nombre) = LOWER(:nombre)")
    Mono<EstadoEntity> findByNombre(@Param("nombre") String nombre);

}
