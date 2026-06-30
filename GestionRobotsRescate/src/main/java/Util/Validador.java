
package Util;

import java.util.Objects;
import Exceptions.RobotInvalidoException;

/**
Clase utilitaria que centraliza las validaciones utilizadas por el sistema.
Proporciona métodos para verificar valores numéricos, cadenas de texto y referencias a objetos.
No puede instanciarse.**/
public class Validador {
    private Validador() {
    }
    
/**
Verifica que un valor entero sea mayor que cero.
@param valor valor a validar.
@param campo nombre del campo asociado al valor.
@throws RobotInvalidoException si el valor es menor o igual a cero.*/
    public static void validarPositivo(int valor, String campo)
            throws RobotInvalidoException {

        if (valor <= 0) {
            throw new RobotInvalidoException(
                    "El campo '" + campo + "' debe ser mayor que cero.");
        }

    }

/**
Verifica que una cadena no sea nula ni esté vacía.
@param texto cadena a validar.
@param campo nombre del campo asociado.
@throws RobotInvalidoException si la cadena es nula o está vacía.*/
public static void validarCadena(String texto, String campo) throws RobotInvalidoException {

    validarNoNulo(texto, campo);

    if (texto.isBlank()) {
        throw new RobotInvalidoException("El campo '" + campo + "' no puede estar vacío.");
    }
}

/**
Verifica que un objeto no sea nulo.
@param objeto objeto a validar.
@param campo nombre del campo asociado.
@param <T> tipo del objeto.*
@throws RobotInvalidoException si el objeto es nulo.*/
public static <T> void validarNoNulo(T objeto, String campo) throws RobotInvalidoException {
        if (Objects.isNull(objeto)) {throw new RobotInvalidoException("El campo '" + campo + "' no puede ser nulo.");
        }
    }
}
