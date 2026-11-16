package cuentas;

import java.time.LocalDate;
import java.util.Arrays;

/**
 * Representa una cuenta corriente de un cajero automático.
 * Guarda quién es el titular de la cuenta y cuánto dinero tiene (saldo).
 */
public class CuentaCorriente {

    // ===== ATRIBUTOS =====
    // Son "private": solo esta clase puede modificarlos directamente (encapsulamiento).
    private String titular;   // Nombre del dueño de la cuenta (obligatorio)
    private Integer saldo;    // Dinero disponible en la cuenta (opcional, parte en 0)

    // ===== ATRIBUTOS DEL REGISTRO DE MOVIMIENTOS =====
    // El array es private para mantener encapsulado el registro, que solo cambia
    // mediante abonar y cargar. Es fijo porque se conservan los 10 últimos movimientos.
    /**
     * Cantidad máxima de movimientos que conserva la cuenta.
     */
    private static final int MAX_MOVIMIENTOS = 10;

    /**
     * Movimientos registrados, ordenados desde el más antiguo al más reciente.
     */
    private final Movimiento[] movimientos;

    /**
     * Cantidad de posiciones ocupadas en el registro de movimientos.
     */
    private int cantidadMovimientos;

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
        this.movimientos = new Movimiento[MAX_MOVIMIENTOS];
        this.cantidadMovimientos = 0;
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

    /**
     * Devuelve el nombre del titular de la cuenta.
     *
     * @return nombre del titular
     */
    public String getTitular() {
        return titular;
    }

    /**
     * Devuelve el saldo disponible de la cuenta.
     *
     * @return saldo de la cuenta
     */
    public Integer getSaldo() {
        return saldo;
    }

    /**
     * Devuelve la cantidad de movimientos registrados actualmente.
     *
     * @return cantidad de movimientos registrados
     */
    public int getCantidadMovimientos() {
        return cantidadMovimientos;
    }

    /**
     * Devuelve una copia del registro con solo las posiciones ocupadas.
     * La copia evita que alguien pueda modificar el registro original desde fuera.
     *
     * @return copia de los movimientos registrados
     */
    public Movimiento[] getMovimientos() {
        return Arrays.copyOf(movimientos, cantidadMovimientos);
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

    // ===== MOVIMIENTOS =====

    /**
     * Registra un movimiento al final del array, descartando el más antiguo si está lleno.
     * Es private para que el registro solo cambie mediante las operaciones de la cuenta.
     *
     * @param movimiento movimiento que se desea registrar
     */
    private void registrarMovimiento(Movimiento movimiento) {
        if (cantidadMovimientos < MAX_MOVIMIENTOS) {
            movimientos[cantidadMovimientos] = movimiento;
            cantidadMovimientos++;
            return;
        }

        // Se recorre desde la posición 1 hasta la última.
        // Cada elemento ocupa la posición anterior y el elemento 0 queda descartado.
        for (int i = 1; i < MAX_MOVIMIENTOS; i++) {
            movimientos[i - 1] = movimientos[i];
        }
        // La última posición queda disponible para el movimiento más reciente.
        movimientos[MAX_MOVIMIENTOS - 1] = movimiento;
    }

    /**
     * Aplica y registra un movimiento de la cuenta.
     * Recibe un Movimiento, que puede ser Abono o Cargo, y aplicarA se invoca
     * de forma polimórfica según la subclase concreta.
     *
     * @param movimiento movimiento que se aplica y registra
     */
    private void aplicarYRegistrar(Movimiento movimiento) {
        saldo = movimiento.aplicarA(saldo);
        registrarMovimiento(movimiento);
    }

    /**
     * Imprime los movimientos registrados de la cuenta.
     * Si no hay movimientos, informa que el registro está vacío.
     */
    public void imprimirMovimientos() {
        if (cantidadMovimientos == 0) {
            System.out.println("No hay movimientos registrados.");
            return;
        }

        System.out.println("Últimos movimientos de " + titular + ":");
        for (int i = 0; i < cantidadMovimientos; i++) {
            System.out.println((i + 1) + ". " + movimientos[i]);
        }
    }

    /**
     * Imprime un resumen de los últimos movimientos, agrupados por tipo.
     * instanceof permite saber de qué subclase es cada objeto guardado como Movimiento.
     * El casting es necesario porque getComision() solo existe en Cargo, no en Movimiento.
     */
    public void imprimirResumenMovimientos() {
        if (cantidadMovimientos == 0) {
            System.out.println("No hay movimientos registrados.");
            return;
        }

        int cantidadAbonos = 0;
        int totalAbonado = 0;
        int cantidadCargos = 0;
        int totalCargado = 0;
        int totalComisiones = 0;

        for (Movimiento movimiento : getMovimientos()) {
            if (movimiento instanceof Abono) {
                cantidadAbonos++;
                totalAbonado += movimiento.getMonto();
            } else if (movimiento instanceof Cargo) {
                cantidadCargos++;
                totalCargado += movimiento.getMonto();
                // Cargo tiene getComision(), pero Movimiento no; por eso se hace casting.
                Cargo cargo = (Cargo) movimiento;
                totalComisiones += cargo.getComision();
            }
        }

        System.out.println("Resumen de los últimos " + cantidadMovimientos + " movimientos:");
        System.out.println("Abonos: " + cantidadAbonos + " (total $" + totalAbonado + ")");
        System.out.println("Cargos: " + cantidadCargos + " (total $" + totalCargado
                + ", comisiones $" + totalComisiones + ")");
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
        aplicarYRegistrar(new Abono(LocalDate.now(), cantidad));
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
        aplicarYRegistrar(new Cargo(LocalDate.now(), cantidad));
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
        aplicarYRegistrar(new Cargo(LocalDate.now(), cantidad, comision));
        return true;
    }
}
