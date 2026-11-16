package cuentas;

import java.time.LocalDate;

/**
 * Representa la información común de un movimiento de la cuenta.
 * Es abstracta porque no existe un movimiento que no sea abono ni cargo.
 */
public abstract class Movimiento implements Transaccion {

    // ===== ATRIBUTOS =====
    // Son private aunque haya herencia; las subclases acceden mediante getters.
    private final Tipo tipo;
    private final LocalDate fecha;
    private final Integer monto;

    /**
     * Tipos de movimiento que puede registrar una cuenta.
     */
    public enum Tipo {
        ABONO,
        CARGO
    }

    // ===== CONSTRUCTORES =====

    /**
     * Construye un movimiento validando su tipo, fecha y monto.
     * Es protected porque este constructor solo lo usan las subclases.
     *
     * @param tipo tipo del movimiento
     * @param fecha fecha en que se registra el movimiento
     * @param monto monto del movimiento
     * @throws IllegalArgumentException si el tipo es nulo, la fecha es nula o el monto no es mayor que cero
     */
    protected Movimiento(Tipo tipo, LocalDate fecha, Integer monto) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de movimiento es obligatorio");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }
        if (monto == null || monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que 0");
        }
        this.tipo = tipo;
        this.fecha = fecha;
        this.monto = monto;
    }

    // ===== GETTERS =====

    /**
     * Devuelve el tipo del movimiento.
     *
     * @return tipo del movimiento
     */
    public Tipo getTipo() {
        return tipo;
    }

    /**
     * Devuelve la fecha del movimiento.
     *
     * @return fecha del movimiento
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Devuelve el monto del movimiento.
     *
     * @return monto del movimiento
     */
    public Integer getMonto() {
        return monto;
    }

    // ===== MÉTODOS =====

    /**
     * Devuelve una representación textual del movimiento.
     *
     * @return fecha, tipo y monto del movimiento
     */
    @Override
    public String toString() {
        return "Fecha: " + fecha + " | Tipo: " + tipo + " | Monto: " + monto;
    }
}
