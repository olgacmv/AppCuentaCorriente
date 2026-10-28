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

    // ===== VALIDACIONES (métodos reutilizables) =====

    /**
     * Comprueba si el titular es válido. Es estático para poder validar un titular
     * antes de crear la cuenta.
     *
     * @param titular nombre del titular que se desea validar
     * @return true si el titular no es nulo ni está en blanco
     */
    public static boolean esTitularValido(String titular) {
        return titular != null && !titular.isBlank();
    }

    /**
     * Verifica que el titular sea obligatorio y devuelve su valor.
     *
     * @param titular nombre del titular que se desea validar
     * @return el titular validado
     * @throws IllegalArgumentException si el titular es nulo o está en blanco
     */
    private String validarTitular(String titular) {
        if (!esTitularValido(titular)) {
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

    /**
     * Verifica que una cantidad sea distinta de nula y mayor que cero.
     *
     * @param cantidad cantidad que se desea validar
     * @return true si la cantidad es válida; false en caso contrario
     */
    private boolean esCantidadValida(Integer cantidad) {
        return cantidad != null && cantidad > 0;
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

    // ===== MÉTODOS toString (sobrescritura y sobrecarga) =====

    /**
     * Devuelve una representación textual de la cuenta.
     *
     * @return titular y saldo de la cuenta
     */
    @Override
    public String toString() {
        return "CuentaCorriente{titular='" + titular + "', saldo=" + saldo + "}";
    }

    /**
     * Sobrecarga de toString: tiene el mismo nombre que toString(), pero recibe
     * un parámetro. A diferencia de toString(), que sobrescribe el método
     * heredado de Object, esta versión permite indicar la moneda.
     *
     * @param moneda moneda que se muestra junto al saldo; si es nula o está en blanco, se usa CLP
     * @return titular y saldo de la cuenta con la moneda indicada
     */
    public String toString(String moneda) {
        String monedaUsada = moneda == null || moneda.isBlank() ? "CLP" : moneda;
        return "Titular: " + titular + " | Saldo: $" + saldo + " " + monedaUsada;
    }

    // ===== OPERACIONES DEL CAJERO =====

    /**
     * Abona una cantidad al saldo si es distinta de nula y mayor que cero.
     *
     * @param cantidad cantidad que se desea abonar
     * @return true si el abono se aplica; false si la cantidad no es válida
     */
    public boolean abonar(Integer cantidad) {
        if (!esCantidadValida(cantidad)) {
            return false;
        }
        saldo += cantidad;
        return true;
    }

    /**
     * Descuenta una cantidad válida del saldo; si supera el saldo disponible, lo deja en cero.
     *
     * @param cantidad cantidad que se desea cargar
     * @return true si la cantidad es válida y se procesa; false si no es válida
     */
    public boolean cargar(Integer cantidad) {
        if (!esCantidadValida(cantidad)) {
            return false;
        }
        saldo = Math.max(0, saldo - cantidad);
        return true;
    }

    /**
     * Sobrecarga de cargar que descuenta la cantidad más una comisión, ambas mayores que cero.
     *
     * @param cantidad cantidad que se desea cargar
     * @param comision comisión que se suma a la cantidad cargada
     * @return true si ambas cantidades son válidas y se procesa; false si alguna no es válida
     */
    public boolean cargar(Integer cantidad, Integer comision) {
        if (!esCantidadValida(cantidad) || !esCantidadValida(comision)) {
            return false;
        }
        return cargar(cantidad + comision);
    }
}
