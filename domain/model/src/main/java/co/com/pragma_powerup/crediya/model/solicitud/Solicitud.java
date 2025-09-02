package co.com.pragma_powerup.crediya.model.solicitud;

import java.math.BigDecimal;
import java.util.regex.Pattern;
import co.com.pragma_powerup.crediya.model.estado.Estado;
import co.com.pragma_powerup.crediya.model.solicitud.exception.SolicitudException;
import co.com.pragma_powerup.crediya.model.solicitud.exception.enums.SolicitudError;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.TipoPrestamo;

public class Solicitud {

    private Integer id;
    private BigDecimal monto;
    private Short plazo;
    private String email;
    private Short estadoId;
    private Short tipoPrestamoId;

    private Estado estado;
    private TipoPrestamo tipoPrestamo;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,63}$");

    public Solicitud() {
    }

    public Solicitud(Integer id, BigDecimal monto, Short plazo, String email, Short estadoId, Short tipoPrestamoId) {

        this.id = id;
        this.monto = monto;
        this.plazo = plazo;
        this.email = email;
        this.estadoId = estadoId;
        this.tipoPrestamoId = tipoPrestamoId;
    }

    public void validate() {

        if (this.monto == null || this.monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new SolicitudException(SolicitudError.MONTO_INVALIDO);
        }
        if (this.plazo == null || this.plazo <= 0) {
            throw new SolicitudException(SolicitudError.PLAZO_INVALIDO);
        }
        if (this.email == null || this.email.trim().isEmpty() || !EMAIL_PATTERN.matcher(this.email).matches()) {
            throw new SolicitudException(SolicitudError.EMAIL_INVALIDO);
        }

    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public Short getPlazo() {
        return plazo;
    }

    public void setPlazo(Short plazo) {
        this.plazo = plazo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Short getEstadoId() {
        return estadoId;
    }

    public void setEstadoId(Short estadoId) {
        this.estadoId = estadoId;
    }

    public Short getTipoPrestamoId() {
        return tipoPrestamoId;
    }

    public void setTipoPrestamoId(Short tipoPrestamoId) {
        this.tipoPrestamoId = tipoPrestamoId;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public TipoPrestamo getTipoPrestamo() {
        return tipoPrestamo;
    }

    public void setTipoPrestamo(TipoPrestamo tipoPrestamo) {
        this.tipoPrestamo = tipoPrestamo;
    }

    @Override
    public String toString() {
        return "Solicitud{" +
                "id=" + id +
                ", monto=" + monto +
                ", plazo=" + plazo +
                ", email='" + email + '\'' +
                ", estadoId=" + estadoId +
                ", tipoPrestamoId=" + tipoPrestamoId +
                ", estado=" + estado +
                ", tipoPrestamo=" + tipoPrestamo +
                '}';
    }
}