package cuentas;

/**
 * Representa una cuenta corriente de un cajero automático.
 * Guarda quién es el titular de la cuenta y cuánto dinero tiene (saldo).
 */
public class CuentaCorriente {

    // ===== ATRIBUTOS =====
    // Son "private": solo esta clase puede modificarlos directamente (encapsulamiento).
    private String titular;   // Nombre del dueño de la cuenta (obligatorio)
    private Integer saldo;    // Dinero disponible en la cuenta (opcional, parte en 0)

    // ===== CONSTRUCTORES =====
    // Hay dos constructores con el mismo nombre pero distintos parámetros:
    // eso es SOBRECARGA de constructores.

    /**
     * Constructor 1: solo con titular.
     * Como el saldo es opcional, la cuenta parte con saldo 0.
     */
    public CuentaCorriente(String titular) {
        this(titular, 0); // Reutiliza el constructor 2, enviando saldo 0
    }

    /**
     * Constructor 2: con titular y saldo inicial.
     * Valida que el titular exista y que el saldo no sea negativo.
     */
    public CuentaCorriente(String titular, Integer saldo) {
        // Validación: el titular es obligatorio, no puede venir vacío
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El titular es obligatorio");
        }
        this.titular = titular;

        // Validación: si el saldo no viene o es negativo, la cuenta parte en 0
        if (saldo == null || saldo < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldo;
        }
    }

    // ===== GETTERS (métodos de acceso) =====
    // Permiten LEER los atributos privados desde otras clases.

    public String getTitular() {
        return titular;
    }

    public Integer getSaldo() {
        return saldo;
    }
}
