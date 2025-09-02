package co.com.pragma_powerup.crediya.model.estado.exception.enums;

public enum EstadoError {

    ESTADO_YA_EXISTE("El estado ya existe", "ESTADO_YA_EXISTE", 409, TypeException.BUSINESS.toString()),
    ESTADO_NO_ENCONTRADO("Estado no encontrado", "ESTADO_NO_ENCONTRADO", 404, TypeException.BUSINESS.toString()),
    ESTADO_INVALIDO("Estado inválido", "ESTADO_INVALIDO", 400, TypeException.VALIDATION.toString()),
    CAMPO_NOMBRE_INVALIDO("El campo nombre es inválido, no puede ser nulo o vacío", "CAMPO_NOMBRE_INVALIDO", 400, TypeException.VALIDATION.toString());

    private final String message;
    private final String code;
    private final Integer status;
    private final String type;

    EstadoError(String message, String code, Integer status, String type) {
        this.message = message;
        this.code = code;
        this.status = status;
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public String getType() {
        return type;
    }

    public String getCode() {
        return code;
    }

    public Integer getStatus() {
        return status;
    }
}
