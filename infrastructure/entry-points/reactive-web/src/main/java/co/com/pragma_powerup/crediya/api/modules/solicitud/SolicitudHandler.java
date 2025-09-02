package co.com.pragma_powerup.crediya.api.modules.solicitud;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.http.MediaType;
import co.com.pragma_powerup.crediya.api.helpers.response.ResponseApiFactory;
import co.com.pragma_powerup.crediya.api.modules.solicitud.dto.NuevaSolicitudRequestDTO;
import co.com.pragma_powerup.crediya.api.modules.solicitud.mapper.SolicitudMapper;
import co.com.pragma_powerup.crediya.usecase.solicitud.SolicitudUseCase;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class SolicitudHandler {

    private final SolicitudUseCase solicitudUseCase;
    private static final Logger logger = LoggerFactory.getLogger(SolicitudHandler.class);

    /**
     * Handles the creation of a new solicitud.
     * 
     * @param serverRequest
     * @return
     */
    public Mono<ServerResponse> saveNewSolicitudHandle(ServerRequest serverRequest) {

        logger.info("Creando nueva solicitud: {}", serverRequest);

        return serverRequest.bodyToMono(NuevaSolicitudRequestDTO.class)
                .map(bodyMono -> {
                    logger.info("Cuerpo de la solicitud: {}", bodyMono);
                    return SolicitudMapper.toDomain(bodyMono);
                })
                .flatMap(solicitudUseCase::save)
                .doOnError(error -> logger.error("Error al crear la solicitud: {}", error.getMessage()))
                .doOnNext(savedSolicitud -> logger.info("Solicitud creada exitosamente: {}", savedSolicitud))
                .map(savedSolicitud -> ResponseApiFactory.responseApi(
                        null,
                        null,
                        true,
                        "Solicitud creada exitosamente",
                        savedSolicitud))
                .flatMap(responseApi -> {
                    logger.info("Solicitud creada exitosamente: {}", responseApi.getMessage());
                    return ServerResponse.status(HttpStatus.CREATED)
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(responseApi);
                });
    }

    public Mono<ServerResponse> findAllSolicitudesHandle(ServerRequest serverRequest) {
        return solicitudUseCase.findAll()
                .collectList()
                .map(solicitudes -> ResponseApiFactory.responseApi(
                        null,
                        null,
                        true,
                        "Solicitudes obtenidas exitosamente",
                        solicitudes))
                .flatMap(responseApi -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(responseApi));
    }

}
