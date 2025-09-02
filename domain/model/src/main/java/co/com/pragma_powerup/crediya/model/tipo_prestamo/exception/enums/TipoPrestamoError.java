package co.com.pragma_powerup.crediya.model.tipo_prestamo.exception.enums;

public enum TipoPrestamoError {

    TIPO_PRESTAMO_YA_EXISTE("Tipo de préstamo ya existe", "tipo_prestamo_ya_existe", 
    409, TypeException.BUSINESS.toString()),

    TIPO_PRESTAMO_NO_ENCONTRADO("Tipo de préstamo no encontrado", "tipo_prestamo_no_encontrado", 
    404, TypeException.BUSINESS.toString()),

    CAMPO_NOMBRE_INVALIDO("El campo nombre es inválido", "campo_nombre_invalido", 
    400, TypeException.VALIDATION.toString()),

    CAMPO_MONTO_MINIMO_INVALIDO("El campo monto mínimo es inválido", "campo_monto_minimo_invalido", 
    400, TypeException.VALIDATION.toString()),

    CAMPO_MONTO_MAXIMO_INVALIDO("El campo monto máximo es inválido", "campo_monto_maximo_invalido", 
    400, TypeException.VALIDATION.toString()),

    CAMPO_TASA_INTERES_INVALIDO("El campo tasa de interés es inválido", "campo_tasa_interes_invalidado", 
    400, TypeException.VALIDATION.toString()),
    
    CAMPO_VALIDACION_AUTOMATICA_INVALIDO("El campo validación automática es inválido", "campo_validacion_automatica_invalido", 
    400, TypeException.VALIDATION.toString());

    private final String message;
    private final String code;
    private final Integer status;
    private final String type;

    TipoPrestamoError(String message, String code, Integer status, String type) {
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
