package co.com.pragma_powerup.crediya.api.modules.solicitud;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;
import co.com.pragma_powerup.crediya.api.helpers.response.ResponseApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import co.com.pragma_powerup.crediya.api.modules.solicitud.dto.NuevaSolicitudRequestDTO;
import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RequestPredicates.path;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import org.springdoc.core.annotations.RouterOperation;

import static org.springframework.web.reactive.function.server.RouterFunctions.nest;

@Configuration
public class SolicitudRouterRest {

    private static final Logger logger = LogManager.getLogger(SolicitudRouterRest.class);

    @Bean
    @RouterOperation(
        path = "/solicitudes",
        method = RequestMethod.POST,
        beanClass = SolicitudHandler.class,
        beanMethod = "saveNewSolicitudHandle",
        operation = @Operation(
            summary = "Crear una nueva solicitud",
            description = "Crea una nueva solicitud en el sistema.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                required = true,
                content = @Content(
                    schema = @Schema(implementation = NuevaSolicitudRequestDTO.class)
                )
            ),
            responses = {
                @ApiResponse(
                    responseCode = "201",
                    description = "Solicitud creada exitosamente",
                    content = @Content(
                        schema = @Schema(implementation = ResponseApi.class)
                    )
                ),
                @ApiResponse(
                    responseCode = "400",
                    description = "Solicitud inválida"
                )
            }
        )
    )
    public RouterFunction<ServerResponse> saveSolicitudRoute(SolicitudHandler handler) {
        logger.info("Entro la solicitud por el endpoint de creación");
        return route(POST("/solicitudes"), handler::saveNewSolicitudHandle);
    }

    @Bean
    @RouterOperation(
        path = "/solicitudes",
        method = RequestMethod.GET,
        beanClass = SolicitudHandler.class,
        beanMethod = "findAllSolicitudesHandle",
        operation = @Operation(
            summary = "Listar todas las solicitudes",
            description = "Obtiene una lista de todas las solicitudes registradas.",
            responses = {
                @ApiResponse(
                    responseCode = "200",
                    description = "Listado de solicitudes obtenido exitosamente",
                    content = @Content(
                        schema = @Schema(implementation = co.com.pragma_powerup.crediya.api.helpers.response.ResponseApi.class)
                    )
                )
            }
        )
    )
    public RouterFunction<ServerResponse> findAllSolicitudesRoute(SolicitudHandler handler) {
        return route(GET("/solicitudes"), handler::findAllSolicitudesHandle);
    }

}