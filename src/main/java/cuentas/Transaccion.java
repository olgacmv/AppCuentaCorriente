package cuentas;

/**
 * Define el contrato (estándar) que toda transacción de la cuenta debe cumplir.
 */
public interface Transaccion {

    /**
     * Aplica la transacción a un saldo y devuelve el saldo resultante.
     *
     * @param saldo saldo antes de aplicar la transacción
     * @return saldo después de aplicar la transacción
     */
    Integer aplicarA(Integer saldo);
}
