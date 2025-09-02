package co.com.pragma_powerup.crediya.model.solicitud.exception.enums;

/**
 * Enum representing various error scenarios related to "Solicitud" (Request).
 */
public enum SolicitudError {


    MONTO_INVALIDO("Error de validacion: El monto debe ser un valor positivo y no nulo.", "CAMPO_MONTO_INVALIDO", 400, TypeException.VALIDATION.toString()),

    PLAZO_INVALIDO("Error de validacion: El plazo debe ser un valor positivo y no nulo.", "CAMPO_PLAZO_INVALIDO", 400, TypeException.VALIDATION.toString()),

    EMAIL_INVALIDO("Error de validacion: El email no tiene un formato válido, no puede ser nulo o vacío.", "CAMPO_EMAIL_INVALIDO", 400, TypeException.VALIDATION.toString()),

    EMAIL_NO_EXISTE("Error de negocio: El email no existe.", "EMAIL_NO_EXISTE", 404, TypeException.BUSINESS.toString()),

    TIPO_PRESTAMO_NO_ENCONTRADO("Error de negocio: El tipo de préstamo no existe.","TIPO_PRESTAMO_NO_ENCONTRADO", 404, TypeException.BUSINESS.toString()),

    ESTADO_NO_ENCONTRADO("Error de negocio: El estado no existe.", "ESTADO_NO_ENCONTRADO", 404, TypeException.BUSINESS.toString()),

    VALIDACION_SOLICITUD_FALLIDA("Error de validacion: La solicitud no cumple con los requisitos.", "VALIDACION_SOLICITUD_FALLIDA", 400, TypeException.VALIDATION.toString());

    private String message;
    private String code;
    private Integer status;
    private String type;

    SolicitudError(String message, String code, Integer status, String type) {
        this.message = message;
        this.code = code;
        this.status = status;
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public String getCode() {
        return code;
    }

    public Integer getStatus() {
        return status;
    }

    public String getType() {
        return type;
    }



}