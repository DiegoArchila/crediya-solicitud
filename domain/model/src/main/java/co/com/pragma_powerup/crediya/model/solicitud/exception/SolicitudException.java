package co.com.pragma_powerup.crediya.model.solicitud.exception;

import co.com.pragma_powerup.crediya.model.solicitud.exception.enums.SolicitudError;

public class SolicitudException extends RuntimeException {

    private final SolicitudError error;

    public SolicitudException(SolicitudError error) {
        super(error.getMessage());
        this.error = error;
    }

    public SolicitudException(SolicitudError error, Throwable cause) {
        super(error.getMessage(), cause);
        this.error = error;
    }

    public SolicitudError getSolicitudError() {
        return error;
    }

}