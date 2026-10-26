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
        this.titular = validarTitular(titular);
        this.saldo = validarSaldo(saldo);
    }

    // ===== VALIDACIONES (métodos privados reutilizables) =====

    /**
     * Verifica que el titular sea obligatorio y devuelve su valor.
     *
     * @param titular nombre del titular que se desea validar
     * @return el titular validado
     * @throws IllegalArgumentException si el titular es nulo o está en blanco
     */
    private String validarTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El titular es obligatorio");
        }
        return titular;
    }

    /**
     * Verifica el saldo y reemplaza los valores nulos o negativos por cero.
     *
     * @param saldo saldo que se desea validar
     * @return el saldo validado
     */
    private Integer validarSaldo(Integer saldo) {
        if (saldo == null || saldo < 0) {
            return 0;
        }
        return saldo;
    }

    // ===== GETTERS (métodos de acceso) =====
    // Permiten LEER los atributos privados desde otras clases.

    public String getTitular() {
        return titular;
    }

    public Integer getSaldo() {
        return saldo;
    }

    // ===== SETTERS =====

    /**
     * Actualiza el titular de la cuenta después de validarlo.
     *
     * @param titular nuevo titular de la cuenta
     */
    public void setTitular(String titular) {
        this.titular = validarTitular(titular);
    }

    /**
     * Actualiza el saldo de la cuenta después de validarlo.
     *
     * @param saldo nuevo saldo de la cuenta
     */
    public void setSaldo(Integer saldo) {
        this.saldo = validarSaldo(saldo);
    }

    // ===== MÉTODO toString =====

    /**
     * Devuelve una representación textual de la cuenta.
     *
     * @return titular y saldo de la cuenta
     */
    @Override
    public String toString() {
        return "CuentaCorriente{titular='" + titular + "', saldo=" + saldo + "}";
    }
}
