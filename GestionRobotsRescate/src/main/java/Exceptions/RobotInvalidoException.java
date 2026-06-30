package Exceptions;

/**
Excepción utilizada cuando los datos de un robot
no cumplen con las reglas de validación del sistema.
 */
public class RobotInvalidoException extends RuntimeException {
    public RobotInvalidoException(String mensaje) {
        super(mensaje);
}
}
