package cuentas;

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
     */
    @Override
    public Integer aplicarA(Integer saldo) {
        return saldo + getMonto();
    }
}
