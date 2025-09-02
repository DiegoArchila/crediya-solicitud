package co.com.pragma_powerup.crediya.api.exception;

import org.springframework.stereotype.Component;
import org.springframework.web.server.WebExceptionHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import co.com.pragma_powerup.crediya.api.helpers.response.ResponseApi;
import co.com.pragma_powerup.crediya.model.estado.exception.EstadoException;
import co.com.pragma_powerup.crediya.model.solicitud.exception.SolicitudException;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.exception.TipoPrestamoException;
import reactor.core.publisher.Mono;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.server.ServerWebExchange;

@Component
@Order(-2)
public class GlobalExceptionHandler implements WebExceptionHandler {

    private static final Logger logger = LogManager.getLogger(GlobalExceptionHandler.class);
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {

        ResponseApi<Object> response;
        HttpStatus status;

        if (ex instanceof SolicitudException solicitudException) {

            response = ResponseApi.builder()
                    .typeException(solicitudException.getSolicitudError().getType())
                    .code(solicitudException.getSolicitudError().getCode())
                    .success(false)
                    .message(solicitudException.getSolicitudError().getMessage())
                    .data(null)
                    .build();

            status = HttpStatus.valueOf(solicitudException.getSolicitudError().getStatus());

            logger.error("Solicitud Exception Error: {}", solicitudException.getMessage());

        } else if (ex instanceof EstadoException estadoException) {

            response = ResponseApi.builder()
                    .typeException(estadoException.getEstadoError().getType())
                    .code(estadoException.getEstadoError().getCode())
                    .success(false)
                    .message(estadoException.getEstadoError().getMessage())
                    .data(null)
                    .build();
            status = HttpStatus.valueOf(estadoException.getEstadoError().getStatus());

            logger.error("Estado Exception Error: {}", estadoException.getMessage());

        } else if (ex instanceof TipoPrestamoException tipoPrestamoException) {

            response = ResponseApi.builder()
                    .typeException(tipoPrestamoException.getTipoPrestamoError().getType())
                    .code(tipoPrestamoException.getTipoPrestamoError().getCode())
                    .success(false)
                    .message(tipoPrestamoException.getTipoPrestamoError().getMessage())
                    .data(null)
                    .build();
            status = HttpStatus.valueOf(tipoPrestamoException.getTipoPrestamoError().getStatus());

            logger.error("TipoPrestamo Exception Error: {}", tipoPrestamoException.getMessage());

        } else {

            logger.error("Se ha producido un error inesperado ERROR", ex);

            response = ResponseApi.builder()
                    .typeException("SYSTEM")
                    .code("INTERNAL_SERVER_ERROR")
                    .success(false)
                    .message(ex.getMessage())
                    .data(null)
                    .build();

            status = HttpStatus.INTERNAL_SERVER_ERROR;
        }

        exchange.getResponse().setStatusCode(status);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

        try {
            byte[] bytes = objectMapper.writeValueAsBytes(response);
            DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
            return exchange.getResponse().writeWith(Mono.just(buffer));
        } catch (Exception e) {
            logger.error("Error serializando la respuesta de error", e);
            return exchange.getResponse().setComplete();
        }
    }
}