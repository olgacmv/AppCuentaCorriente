package cuentas;

import excepciones.ExcepcionNegocio;

/**
 * Excepción de negocio del cajero que indica que el número de cuenta
 * seleccionado no existe, equivalente a la PacienteNoEncontradoException
 * del ejemplo de la consigna.
 */
public class CuentaNoEncontradaException extends ExcepcionNegocio {

    /**
     * Crea una excepción para indicar que no se encontró una cuenta.
     *
     * @param mensaje descripción del error
     */
    public CuentaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
