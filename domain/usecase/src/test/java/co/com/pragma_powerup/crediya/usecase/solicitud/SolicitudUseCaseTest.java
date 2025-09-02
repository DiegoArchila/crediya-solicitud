package co.com.pragma_powerup.crediya.usecase.solicitud;

import co.com.pragma_powerup.crediya.model.solicitud.Solicitud;
import co.com.pragma_powerup.crediya.model.solicitud.exception.SolicitudException;
import co.com.pragma_powerup.crediya.model.solicitud.gateways.SolicitudRepository;
import co.com.pragma_powerup.crediya.usecase.estado.EstadoUseCase;
import co.com.pragma_powerup.crediya.usecase.tipo_prestamo.TipoPrestamoUseCase;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.TipoPrestamo;
import co.com.pragma_powerup.crediya.model.estado.Estado;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class SolicitudUseCaseTest {
    @Test
    void save_validacionExitosa() {
        Solicitud solicitud = new Solicitud();
        solicitud.setTipoPrestamoId(tipoPrestamoValido.getId());
        solicitud.setEstadoId(estadoValido.getId());
        solicitud.setMonto(new java.math.BigDecimal("2000.00"));
        solicitud.setPlazo((short) 24);
        solicitud.setEmail("valido@email.com");
        when(tipoPrestamoUseCase.findById(tipoPrestamoValido.getId())).thenReturn(Mono.just(tipoPrestamoValido));
        when(estadoUseCase.findByNombre(any())).thenReturn(Mono.just(estadoValido));
        when(solicitudRepository.save(any())).thenReturn(Mono.empty());
        StepVerifier.create(solicitudUseCase.save(solicitud))
                .verifyComplete();
    }

    @Mock
    private SolicitudRepository solicitudRepository;
    @Mock
    private TipoPrestamoUseCase tipoPrestamoUseCase;
    @Mock
    private EstadoUseCase estadoUseCase;

    @InjectMocks
    private SolicitudUseCase solicitudUseCase;

    private TipoPrestamo tipoPrestamoValido;
    private TipoPrestamo tipoPrestamoInvalido;
    private Estado estadoValido;
    private Estado estadoInvalido;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);
        solicitudUseCase = new SolicitudUseCase(solicitudRepository, tipoPrestamoUseCase, estadoUseCase);

        tipoPrestamoValido = new TipoPrestamo();

        tipoPrestamoValido.setId((short) 1);
        tipoPrestamoValido.setNombre("Personal");
        tipoPrestamoValido.setMontoMinimo(new java.math.BigDecimal("500.00"));
        tipoPrestamoValido.setMontoMaximo(new java.math.BigDecimal("5000.00"));
        tipoPrestamoValido.setTasaInteres(new java.math.BigDecimal("5.5"));
        tipoPrestamoValido.setValidacionAutomatica(true);

        tipoPrestamoInvalido = new TipoPrestamo();
        tipoPrestamoInvalido.setId((short) 2);
        tipoPrestamoInvalido.setNombre("Invalido");
        tipoPrestamoInvalido.setMontoMinimo(new java.math.BigDecimal("0.00"));
        tipoPrestamoInvalido.setMontoMaximo(new java.math.BigDecimal("0.00"));
        tipoPrestamoInvalido.setTasaInteres(new java.math.BigDecimal("0.0"));
        tipoPrestamoInvalido.setValidacionAutomatica(false);

        estadoValido = new Estado();
        estadoValido.setId((short) 1);
        estadoValido.setNombre("Pendiente por revision");
        estadoValido.setDescripcion("Pendiente");
        estadoInvalido = new Estado();
        estadoInvalido.setId((short) 2);
        estadoInvalido.setNombre("Invalido");
        estadoInvalido.setDescripcion("No existe");
    }

    @Test
    void save_success() {

        Solicitud solicitud = new Solicitud();
        solicitud.setTipoPrestamoId((short) 1);
        solicitud.setEstadoId((short) 1);
        solicitud.setMonto(new java.math.BigDecimal("1000.00"));
        solicitud.setPlazo((short) 12);
        solicitud.setEmail("test@email.com");

        TipoPrestamo tipoPrestamo = new TipoPrestamo();
        tipoPrestamo.setId((short) 1);
        tipoPrestamo.setNombre("Personal");
        tipoPrestamo.setMontoMinimo(new java.math.BigDecimal("500.00"));
        tipoPrestamo.setMontoMaximo(new java.math.BigDecimal("5000.00"));
        tipoPrestamo.setTasaInteres(new java.math.BigDecimal("5.5"));
        tipoPrestamo.setValidacionAutomatica(true);

        Estado estado = new Estado();
        estado.setId((short) 1);
        estado.setNombre("Pendiente por revision");
        estado.setDescripcion("Pendiente");
        when(tipoPrestamoUseCase.findById(any())).thenReturn(Mono.just(tipoPrestamo));
        when(estadoUseCase.findByNombre(any())).thenReturn(Mono.just(estado));
        when(solicitudRepository.save(any())).thenReturn(Mono.empty());

        StepVerifier.create(solicitudUseCase.save(solicitud))
                .verifyComplete();
    }

    @Test
    void save_tipoPrestamoNoEncontrado() {

        Solicitud solicitud = new Solicitud();
        solicitud.setTipoPrestamoId((short) 1);
        solicitud.setMonto(new java.math.BigDecimal("1000.00"));
        solicitud.setPlazo((short) 12);
        solicitud.setEmail("test@email.com");
        when(tipoPrestamoUseCase.findById(any())).thenReturn(Mono.empty());

        StepVerifier.create(solicitudUseCase.save(solicitud))
                .expectError(SolicitudException.class)
                .verify();
    }

    @Test
    void save_estadoNoEncontrado() {

        Solicitud solicitud = new Solicitud();
        solicitud.setTipoPrestamoId((short) 1);
        solicitud.setEstadoId((short) 1);
        solicitud.setMonto(new java.math.BigDecimal("1000.00"));
        solicitud.setPlazo((short) 12);
        solicitud.setEmail("test@email.com");

        TipoPrestamo tipoPrestamo = new TipoPrestamo();
        tipoPrestamo.setId((short) 1);
        tipoPrestamo.setNombre("Personal");
        tipoPrestamo.setMontoMinimo(new java.math.BigDecimal("500.00"));
        tipoPrestamo.setMontoMaximo(new java.math.BigDecimal("5000.00"));
        tipoPrestamo.setTasaInteres(new java.math.BigDecimal("5.5"));
        tipoPrestamo.setValidacionAutomatica(true);
        when(tipoPrestamoUseCase.findById(any())).thenReturn(Mono.just(tipoPrestamo));
        when(estadoUseCase.findByNombre(any())).thenReturn(Mono.empty());

        StepVerifier.create(solicitudUseCase.save(solicitud))
                .expectError(SolicitudException.class)
                .verify();
    }

    @Test
    void save_tipoPrestamoValido_estadoValido() {

        Solicitud solicitud = new Solicitud();
        solicitud.setTipoPrestamoId(tipoPrestamoValido.getId());
        solicitud.setEstadoId(estadoValido.getId());
        solicitud.setMonto(new java.math.BigDecimal("1000.00"));
        solicitud.setPlazo((short) 12);
        solicitud.setEmail("test@email.com");
        when(tipoPrestamoUseCase.findById(tipoPrestamoValido.getId())).thenReturn(Mono.just(tipoPrestamoValido));
        when(estadoUseCase.findByNombre(any())).thenReturn(Mono.just(estadoValido));
        when(solicitudRepository.save(any())).thenReturn(Mono.empty());
        StepVerifier.create(solicitudUseCase.save(solicitud))
                .verifyComplete();

    }

    @Test
    void save_tipoPrestamoInvalido() {

        Solicitud solicitud = new Solicitud();
        solicitud.setTipoPrestamoId(tipoPrestamoInvalido.getId());
        solicitud.setEstadoId(estadoValido.getId());
        solicitud.setMonto(new java.math.BigDecimal("1000.00"));
        solicitud.setPlazo((short) 12);
        solicitud.setEmail("test@email.com");
        when(tipoPrestamoUseCase.findById(tipoPrestamoInvalido.getId())).thenReturn(Mono.empty());
        StepVerifier.create(solicitudUseCase.save(solicitud))
                .expectError(SolicitudException.class)
                .verify();
    }

    @Test
    void save_estadoInvalido() {

        Solicitud solicitud = new Solicitud();
        solicitud.setTipoPrestamoId(tipoPrestamoValido.getId());
        solicitud.setEstadoId(estadoInvalido.getId());
        solicitud.setMonto(new java.math.BigDecimal("1000.00"));
        solicitud.setPlazo((short) 12);
        solicitud.setEmail("test@email.com");
        when(tipoPrestamoUseCase.findById(tipoPrestamoValido.getId())).thenReturn(Mono.just(tipoPrestamoValido));
        when(estadoUseCase.findByNombre("Pendiente por revision")).thenReturn(Mono.empty());
        StepVerifier.create(solicitudUseCase.save(solicitud))
                .expectError(SolicitudException.class)
                .verify();
    }
}
