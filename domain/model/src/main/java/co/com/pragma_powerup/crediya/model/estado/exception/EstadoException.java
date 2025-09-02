package co.com.pragma_powerup.crediya.model.estado.exception;

import co.com.pragma_powerup.crediya.model.estado.exception.enums.EstadoError;

public class EstadoException extends RuntimeException {

private final EstadoError error;

    public EstadoException(EstadoError error) {
        super(error.getMessage());
        this.error = error;
    }

    public EstadoException(EstadoError error, Throwable cause) {
        super(error.getMessage(), cause);
        this.error = error;
    }

    public EstadoError getEstadoError() {
        return error;
    }
}
