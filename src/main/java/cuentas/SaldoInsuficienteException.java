package cuentas;

import excepciones.ExcepcionNegocio;

/**
 * Excepción de negocio propia del cajero para la regla que impide cargar más
 * que el saldo disponible. Al heredar de {@link ExcepcionNegocio}, extiende la
 * librería reutilizable sin modificarla.
 */
public class SaldoInsuficienteException extends ExcepcionNegocio {

    /**
     * Crea una excepción para indicar que el saldo no cubre el cargo.
     *
     * @param mensaje descripción del error
     */
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
