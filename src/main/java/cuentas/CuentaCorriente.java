package cuentas;

import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import excepciones.Validador;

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
    private final LocalDate fechaApertura;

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
     *
     * @throws DatoInvalidoException si el titular es inválido
     */
    public CuentaCorriente(String titular) {
        this(titular, 0, LocalDate.now());
    }

    /**
     * Constructor 2: con titular y saldo inicial.
     * Valida que el titular exista y que el saldo no sea negativo.
     *
     * @throws DatoInvalidoException si el titular es inválido o el saldo es negativo
     */
    public CuentaCorriente(String titular, Integer saldo) {
        this(titular, saldo, LocalDate.now());
    }

    /**
     * Construye una cuenta con titular, saldo inicial y fecha de apertura.
     *
     * @param titular nombre del titular de la cuenta
     * @param saldo saldo inicial de la cuenta
     * @param fechaApertura fecha en que se abrió la cuenta
     * @throws DatoInvalidoException si el titular es inválido o el saldo es negativo
     * @throws FechaInvalidaException si la fecha de apertura es nula o futura
     */
    public CuentaCorriente(String titular, Integer saldo, LocalDate fechaApertura) {
        if (fechaApertura == null) {
            throw new FechaInvalidaException("La fecha de apertura de la cuenta es obligatoria.");
        }
        if (fechaApertura.isAfter(LocalDate.now())) {
            throw new FechaInvalidaException("La fecha de apertura "
                    + Validador.formatearFecha(fechaApertura) + " es futura.");
        }
        this.titular = validarTitular(titular);
        this.saldo = validarSaldo(saldo);
        this.fechaApertura = fechaApertura;
        this.movimientos = new Movimiento[MAX_MOVIMIENTOS];
        this.cantidadMovimientos = 0;
    }

    // ===== VALIDACIONES (métodos reutilizables) =====

    /**
     * Comprueba si el titular es válido. Es estático para poder validar un titular
     * antes de crear la cuenta.
     *
     * @param titular nombre del titular que se desea validar
     * @return true si el titular no es nulo, no está en blanco y contiene solo letras y espacios
     */
    public static boolean esTitularValido(String titular) {
        return titular != null && !titular.isBlank()
                && Validador.contieneSoloLetrasYEspacios(titular.trim());
    }

    /**
     * Verifica que el titular sea obligatorio y devuelve su valor.
     *
     * @param titular nombre del titular que se desea validar
     * @return el titular validado
     * @throws DatoInvalidoException si el titular es nulo, está en blanco o contiene caracteres no permitidos
     */
    private String validarTitular(String titular) {
        return Validador.validarSoloLetras(titular, "titular");
    }

    /**
     * Verifica el saldo y reemplaza el valor nulo por cero.
     *
     * @param saldo saldo que se desea validar
     * @return el saldo validado
     * @throws DatoInvalidoException si el saldo es negativo
     */
    private Integer validarSaldo(Integer saldo) {
        if (saldo == null) {
            return 0;
        }
        if (saldo < 0) {
            throw new DatoInvalidoException(
                    "El campo saldo no puede ser negativo. Se ingresó: " + saldo);
        }
        return saldo;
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
     * Devuelve la fecha de apertura de la cuenta.
     *
     * @return fecha de apertura
     */
    public LocalDate getFechaApertura() {
        return fechaApertura;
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

    /**
     * Devuelve un movimiento contando desde 1, donde 1 corresponde al más antiguo.
     *
     * @param numero número del movimiento que se desea consultar
     * @return movimiento correspondiente al número indicado
     * @throws DatoInvalidoException si el número está fuera de los movimientos registrados
     */
    public Movimiento getMovimiento(int numero) {
        if (numero < 1 || numero > cantidadMovimientos) {
            throw new DatoInvalidoException("El movimiento N° " + numero + " no existe. La cuenta tiene "
                    + cantidadMovimientos + " movimientos.");
        }
        // Se valida el rango antes de convertir el número contado desde 1 a índice desde 0,
        // evitando que una posición inválida provoque ArrayIndexOutOfBoundsException.
        return movimientos[numero - 1];
    }

    // ===== SETTERS =====

    /**
     * Actualiza el titular de la cuenta después de validarlo.
     *
     * @param titular nuevo titular de la cuenta
     * @throws DatoInvalidoException si el titular es nulo, está en blanco o contiene caracteres no permitidos
     */
    public void setTitular(String titular) {
        this.titular = validarTitular(titular);
    }

    /**
     * Actualiza el saldo de la cuenta después de validarlo.
     *
     * @param saldo nuevo saldo de la cuenta
     * @throws DatoInvalidoException si el saldo es negativo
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
        // Con el diseño actual esto nunca ocurre: el arreglo es final y se crea en el constructor.
        // La validación protege el método si el diseño cambia.
        if (movimientos == null) {
            throw new IllegalStateException("El registro de movimientos no está inicializado.");
        }
        if (cantidadMovimientos < MAX_MOVIMIENTOS) {
            movimientos[cantidadMovimientos] = movimiento;
            cantidadMovimientos++;
            return;
        }

        // Se recorre desde la posición 1 hasta la última.
        // Cada elemento ocupa la posición anterior y el elemento 0 queda descartado.
        // El límite i < MAX_MOVIMIENTOS evita acceder más allá del largo del arreglo.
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
     * @throws SaldoInsuficienteException si el movimiento es un cargo que supera el saldo
     */
    private void aplicarYRegistrar(Movimiento movimiento) {
        saldo = movimiento.aplicarA(saldo);
        registrarMovimiento(movimiento);
    }

    /**
     * Valida que la fecha del movimiento no sea futura ni anterior al último
     * movimiento ni anterior a la apertura, para mantener el registro en orden
     * cronológico. Es público para que el cajero pueda validar la fecha apenas
     * se ingresa.
     *
     * @param fecha fecha que se desea validar
     * @throws FechaInvalidaException si la fecha es nula, futura, anterior a la apertura o al último movimiento
     */
    public void validarFechaMovimiento(LocalDate fecha) {
        if (fecha == null) {
            throw new FechaInvalidaException("La fecha del movimiento es obligatoria.");
        }
        if (fecha.isAfter(LocalDate.now())) {
            throw new FechaInvalidaException("La fecha " + Validador.formatearFecha(fecha)
                    + " es futura. No se pueden registrar movimientos con fecha posterior a hoy.");
        }
        if (fecha.isBefore(fechaApertura)) {
            throw new FechaInvalidaException("La fecha " + Validador.formatearFecha(fecha)
                    + " es anterior a la apertura de la cuenta ("
                    + Validador.formatearFecha(fechaApertura) + ").");
        }
        if (cantidadMovimientos > 0) {
            LocalDate fechaUltimo = movimientos[cantidadMovimientos - 1].getFecha();
            if (fecha.isBefore(fechaUltimo)) {
                throw new FechaInvalidaException("La fecha " + Validador.formatearFecha(fecha)
                        + " es anterior al último movimiento de la cuenta ("
                        + Validador.formatearFecha(fechaUltimo) + "). Los movimientos se registran en orden.");
            }
        }
    }

    /**
     * Comprueba si un abono puede sumarse al saldo antes de solicitar la fecha.
     * {@code Abono.aplicarA} mantiene la validación como respaldo.
     *
     * @param monto monto que se desea abonar
     * @throws DatoInvalidoException si el abono supera el saldo máximo permitido
     */
    public void validarAbonoPosible(int monto) {
        try {
            Math.addExact(saldo, monto);
        } catch (ArithmeticException e) {
            throw new DatoInvalidoException("El abono supera el saldo máximo permitido ($"
                    + Integer.MAX_VALUE + ").", e);
        }
    }

    /**
     * Comprueba si el saldo alcanza para cubrir un cargo y su comisión.
     * Esta validación permite avisar al usuario antes de solicitar más datos;
     * {@code Cargo.aplicarA} conserva la comprobación como respaldo final.
     *
     * @param monto monto del cargo
     * @param comision comisión del cargo
     * @throws SaldoInsuficienteException si el total supera el saldo disponible
     */
    public void validarSaldoSuficiente(int monto, int comision) {
        long total = (long) monto + comision;
        if (total > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente: se intentó cargar $"
                    + total + " y el saldo disponible es $" + saldo + ".");
        }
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
     * Abona una cantidad al saldo en la fecha indicada.
     *
     * @param cantidad cantidad que se desea abonar
     * @param fecha fecha del movimiento
     * @throws DatoInvalidoException si la cantidad no es mayor que cero
     * @throws FechaInvalidaException si la fecha es nula, futura o anterior al último movimiento
     */
    public void abonar(Integer cantidad, LocalDate fecha) {
        validarFechaMovimiento(fecha);
        Validador.validarPositivo(cantidad, "monto");
        aplicarYRegistrar(new Abono(fecha, cantidad));
    }

    /**
     * Abona una cantidad al saldo usando la fecha actual.
     *
     * @param cantidad cantidad que se desea abonar
     * @throws DatoInvalidoException si la cantidad no es mayor que cero
     */
    public void abonar(Integer cantidad) {
        abonar(cantidad, LocalDate.now());
    }

    /**
     * Descuenta una cantidad del saldo en la fecha indicada.
     *
     * @param cantidad cantidad que se desea cargar
     * @param fecha fecha del movimiento
     * @throws DatoInvalidoException si la cantidad no es mayor que cero
     * @throws FechaInvalidaException si la fecha es nula, futura o anterior al último movimiento
     * @throws SaldoInsuficienteException si la cantidad supera el saldo disponible
     */
    public void cargar(Integer cantidad, LocalDate fecha) {
        validarFechaMovimiento(fecha);
        Validador.validarPositivo(cantidad, "monto");
        aplicarYRegistrar(new Cargo(fecha, cantidad));
    }

    /**
     * Descuenta una cantidad del saldo usando la fecha actual.
     *
     * @param cantidad cantidad que se desea cargar
     * @throws DatoInvalidoException si la cantidad no es mayor que cero
     * @throws SaldoInsuficienteException si la cantidad supera el saldo disponible
     */
    public void cargar(Integer cantidad) {
        cargar(cantidad, LocalDate.now());
    }

    /**
     * Descuenta una cantidad y su comisión del saldo en la fecha indicada.
     *
     * @param cantidad cantidad que se desea cargar
     * @param comision comisión que se suma a la cantidad cargada
     * @param fecha fecha del movimiento
     * @throws DatoInvalidoException si la cantidad o la comisión no son mayores que cero
     * @throws FechaInvalidaException si la fecha es nula, futura o anterior al último movimiento
     * @throws SaldoInsuficienteException si el total supera el saldo disponible
     */
    public void cargar(Integer cantidad, Integer comision, LocalDate fecha) {
        validarFechaMovimiento(fecha);
        Validador.validarPositivo(cantidad, "monto");
        Validador.validarPositivo(comision, "comisión");
        aplicarYRegistrar(new Cargo(fecha, cantidad, comision));
    }

    /**
     * Descuenta una cantidad y su comisión del saldo usando la fecha actual.
     *
     * @param cantidad cantidad que se desea cargar
     * @param comision comisión que se suma a la cantidad cargada
     * @throws DatoInvalidoException si la cantidad o la comisión no son mayores que cero
     * @throws SaldoInsuficienteException si el total supera el saldo disponible
     */
    public void cargar(Integer cantidad, Integer comision) {
        cargar(cantidad, comision, LocalDate.now());
    }
}
