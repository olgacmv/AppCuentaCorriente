package cuentas;

import excepciones.DatoInvalidoException;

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
     * @throws DatoInvalidoException si el monto no es positivo o la comisión es nula o negativa
     * @throws excepciones.FechaInvalidaException si la fecha es nula
     */
    public Cargo(LocalDate fecha, Integer monto, Integer comision) {
        super(Tipo.CARGO, fecha, monto);
        if (comision == null || comision < 0) {
            throw new DatoInvalidoException("La comisión no puede ser negativa.");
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
     * Descuenta el monto y la comisión si el saldo disponible los cubre.
     *
     * @param saldo saldo antes de aplicar el cargo
     * @return saldo resultante
     * @throws SaldoInsuficienteException si el saldo es menor que el monto más la comisión
     */
    @Override
    public Integer aplicarA(Integer saldo) {
        long total = (long) getMonto() + comision;
        if (saldo < total) {
            // La regla de negocio queda centralizada aquí; al fallar antes de modificar
            // el saldo y registrar el movimiento, una operación rechazada no deja rastro.
            throw new SaldoInsuficienteException("Saldo insuficiente: se intentó cargar $"
                    + total + " y el saldo disponible es $" + saldo + ".");
        }
        return (int) (saldo - total);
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
