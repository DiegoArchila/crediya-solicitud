package co.com.pragma_powerup.crediya.model.tipo_prestamo.exception;

import co.com.pragma_powerup.crediya.model.tipo_prestamo.exception.enums.TipoPrestamoError;

public class TipoPrestamoException extends RuntimeException {

   private final TipoPrestamoError error;

    public TipoPrestamoException(TipoPrestamoError error) {
        super(error.getMessage());
        this.error = error;
    }

    public TipoPrestamoException(TipoPrestamoError error, Throwable cause) {
        super(error.getMessage(), cause);
        this.error = error;
    }

    public TipoPrestamoError getTipoPrestamoError() {
        return error;
    }
    
}