package co.com.pragma_powerup.crediya.r2dbc.modules.tipo_prestamo;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import co.com.pragma_powerup.crediya.r2dbc.modules.tipo_prestamo.entity.TipoPrestamoEntity;
import reactor.core.publisher.Mono;

public interface TipoPrestamoReactiveRepository
        extends ReactiveCrudRepository<TipoPrestamoEntity, Short>,
        ReactiveQueryByExampleExecutor<TipoPrestamoEntity> {

    @Query("SELECT * FROM tipos_prestamo WHERE nombre = :nombre")
    Mono<TipoPrestamoEntity> findByNombre(@Param("nombre") String nombre);

}   