package co.com.pragma_powerup.crediya.model.tipo_prestamo;

import java.math.BigDecimal;

import co.com.pragma_powerup.crediya.model.tipo_prestamo.exception.TipoPrestamoException;
import co.com.pragma_powerup.crediya.model.tipo_prestamo.exception.enums.TipoPrestamoError;

public class TipoPrestamo {

    private Short id; //SMALLSERIAL
    private String nombre; //VARCHAR(255)
    private BigDecimal montoMinimo; //NUMERIC(12,2), monto_minimo
    private BigDecimal montoMaximo; //NUMERIC(12,2), monto_maximo
    private BigDecimal tasaInteres; //DECIMAL(5,2), tasa_interes
    private Boolean validacionAutomatica; //BOOLEAN, validacion_automatica

    public TipoPrestamo() {
    }

    public TipoPrestamo(Short id, String nombre, BigDecimal montoMinimo, BigDecimal montoMaximo, BigDecimal tasaInteres, Boolean validacionAutomatica) {
        this.id = id;
        this.nombre = nombre;
        this.montoMinimo = montoMinimo;
        this.montoMaximo = montoMaximo;
        this.tasaInteres = tasaInteres;
        this.validacionAutomatica = validacionAutomatica;
    }

    public void validar() {

        if (this.nombre == null || this.nombre.trim().isEmpty()) {
            throw new TipoPrestamoException(
                TipoPrestamoError.CAMPO_NOMBRE_INVALIDO);
        }
        if (this.montoMinimo == null) {
            throw new TipoPrestamoException(
                TipoPrestamoError.CAMPO_MONTO_MINIMO_INVALIDO);
        }
        if (this.montoMaximo == null) {
            throw new TipoPrestamoException(
                TipoPrestamoError.CAMPO_MONTO_MAXIMO_INVALIDO);
        }
        if (this.tasaInteres == null) {
            throw new TipoPrestamoException(
                TipoPrestamoError.CAMPO_TASA_INTERES_INVALIDO);
        }
        if (this.validacionAutomatica == null) {
            throw new TipoPrestamoException(
                TipoPrestamoError.CAMPO_VALIDACION_AUTOMATICA_INVALIDO);
        }

        if (this.montoMinimo.compareTo(BigDecimal.ZERO) < 0) {
            throw new TipoPrestamoException(
                TipoPrestamoError.CAMPO_MONTO_MINIMO_INVALIDO);
        }
        if (this.montoMaximo.compareTo(BigDecimal.ZERO) < 0) {
            throw new TipoPrestamoException(
                TipoPrestamoError.CAMPO_MONTO_MAXIMO_INVALIDO);
        }
        if (this.montoMinimo.compareTo(this.montoMaximo) > 0) {
            throw new TipoPrestamoException(
                TipoPrestamoError.CAMPO_MONTO_MINIMO_INVALIDO);
        }
        
    }

    public Short getId() { return id; }
    public void setId(Short id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public BigDecimal getMontoMinimo() { return montoMinimo; }
    public void setMontoMinimo(BigDecimal montoMinimo) { this.montoMinimo = montoMinimo; }
    public BigDecimal getMontoMaximo() { return montoMaximo; }
    public void setMontoMaximo(BigDecimal montoMaximo) { this.montoMaximo = montoMaximo; }
    public BigDecimal getTasaInteres() { return tasaInteres; }
    public void setTasaInteres(BigDecimal tasaInteres) { this.tasaInteres = tasaInteres; }
    public Boolean getValidacionAutomatica() { return validacionAutomatica; }
    public void setValidacionAutomatica(Boolean validacionAutomatica) { this.validacionAutomatica = validacionAutomatica; }

    @Override
    public String toString() {
        return "TipoPrestamo{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", montoMinimo=" + montoMinimo +
                ", montoMaximo=" + montoMaximo +
                ", tasaInteres=" + tasaInteres +
                ", validacionAutomatica=" + validacionAutomatica +
                '}';
    }
}