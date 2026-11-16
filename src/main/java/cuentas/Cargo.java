package cuentas;

import java.time.LocalDate;

/**
 * Representa un cargo que descuenta un monto y una comisión del saldo.
 */
public class Cargo extends Movimiento {

    // ===== ATRIBUTOS =====

    private final Integer comision;

    // ===== CONSTRUCTORES =====

    /**
     * Construye un cargo sin comisión.
     * this(...) llama a otro constructor de la misma clase.
     *
     * @param fecha fecha en que se registra el cargo
     * @param monto monto que se descuenta del saldo
     */
    public Cargo(LocalDate fecha, Integer monto) {
        this(fecha, monto, 0);
    }

    /**
     * Construye un cargo con una comisión.
     * super(...) llama al constructor de la clase madre.
     *
     * @param fecha fecha en que se registra el cargo
     * @param monto monto que se descuenta del saldo
     * @param comision comisión que se suma al monto descontado
     * @throws IllegalArgumentException si la comisión es nula o negativa
     */
    public Cargo(LocalDate fecha, Integer monto, Integer comision) {
        super(Tipo.CARGO, fecha, monto);
        if (comision == null || comision < 0) {
            throw new IllegalArgumentException("La comisión no puede ser negativa");
        }
        this.comision = comision;
    }

    // ===== GETTERS =====

    /**
     * Devuelve la comisión del cargo.
     *
     * @return comisión del cargo
     */
    public Integer getComision() {
        return comision;
    }

    // ===== MÉTODOS =====

    /**
     * Descuenta el monto y la comisión, sin permitir un saldo negativo.
     *
     * @param saldo saldo antes de aplicar el cargo
     * @return saldo resultante, como mínimo cero
     */
    @Override
    public Integer aplicarA(Integer saldo) {
        return Math.max(0, saldo - getMonto() - comision);
    }

    /**
     * Devuelve una representación textual del cargo.
     *
     * @return datos del movimiento y su comisión
     */
    @Override
    public String toString() {
        return super.toString() + " | Comisión: " + comision;
    }
}
