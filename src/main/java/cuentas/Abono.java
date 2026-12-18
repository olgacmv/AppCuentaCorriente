package cuentas;

import excepciones.DatoInvalidoException;

import java.time.LocalDate;

/**
 * Representa un abono que incrementa el saldo de la cuenta.
 */
public class Abono extends Movimiento {

    // ===== CONSTRUCTORES =====

    /**
     * Construye un abono con su fecha y monto.
     * super(...) llama al constructor de la clase madre Movimiento, que valida la fecha y el monto.
     *
     * @param fecha fecha en que se registra el abono
     * @param monto monto que se suma al saldo
     */
    public Abono(LocalDate fecha, Integer monto) {
        super(Tipo.ABONO, fecha, monto);
    }

    // ===== MÉTODOS =====

    /**
     * Suma el monto del abono al saldo recibido.
     *
     * @param saldo saldo antes de aplicar el abono
     * @return saldo incrementado con el monto del abono
     * @throws DatoInvalidoException si la suma supera el máximo permitido
     */
    @Override
    public Integer aplicarA(Integer saldo) {
        // Sin esta protección, una suma que supera el máximo de un int "da la
        // vuelta" a un número negativo sin avisar (desbordamiento). Cargo.aplicarA
        // ya evita el desbordamiento sumando el monto y la comisión como long.
        // La excepción ocurre antes de cambiar el saldo o registrar el movimiento,
        // por lo que un abono rechazado no deja rastro.
        try {
            return Math.addExact(saldo, getMonto());
        } catch (ArithmeticException e) {
            throw new DatoInvalidoException("El abono supera el saldo máximo permitido ($"
                    + Integer.MAX_VALUE + ").", e);
        }
    }
}
