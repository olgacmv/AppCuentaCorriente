package app;

import cuentas.CuentaCorriente;
import cuentas.CuentaNoEncontradaException;
import cuentas.SaldoInsuficienteException;
import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import excepciones.Validador;

/**
 * Demuestra cuatro tipos de errores: sintáctico (de escritura), de tipos
 * (semántico, también detectado por el compilador), lógico y de ejecución
 * ({@code Exception}), además de distintas formas de capturar excepciones.
 * Un error sintáctico viola las reglas de escritura de Java y evita que el
 * programa se ejecute, como olvidar un punto y coma. Un error de tipos tiene
 * una escritura válida, pero el compilador rechaza una asignación cuyo valor
 * no corresponde al tipo de la variable. Un error lógico compila y se ejecuta,
 * pero entrega un resultado incorrecto porque una regla está mal escrita,
 * por ejemplo usar {@code >=} en vez de {@code >}; Java no lo avisa. Un error
 * de ejecución ({@code Exception}) ocurre mientras corre el programa cuando
 * algo no se puede realizar, como dividir por cero, acceder a un índice fuera
 * del arreglo o convertir {@code "abc"} a número; si no se controla con
 * {@code try/catch}, el programa se detiene.
 */
public final class DemostracionErrores {

    /*
     * ===== EJEMPLOS DE ERRORES SINTÁCTICOS =====
     *
     * int monto = 500
     * Error aproximado del compilador: "';' expected"
     * Línea correcta: int monto = 500;
     *
     * System.out.println("Saldo: " + saldo
     * Error aproximado del compilador: "')' expected"
     * Línea correcta: System.out.println("Saldo: " + saldo);
     *
     */

    /*
     * ===== EJEMPLOS DE ERRORES DE TIPOS (SEMÁNTICOS) =====
     *
     * La línea está bien escrita, pero el compilador la rechaza porque el tipo
     * del valor no corresponde al de la variable.
     *
     * String titular = 123;
     * Error aproximado del compilador:
     * "incompatible types: int cannot be converted to String"
     * Línea correcta: String titular = "123";
     *
     * int monto = "500";
     * Error aproximado del compilador:
     * "incompatible types: String cannot be converted to int"
     * Línea correcta: int monto = 500;
     */

    // ===== CONSTRUCTORES =====

    private DemostracionErrores() {
    }

    // ===== MÉTODOS =====

    /**
     * Compara capturas específicas y genéricas, y muestra el riesgo de capturar
     * errores que no eran los esperados.
     */
    public static void compararCapturaGenericaYEspecifica() {
        int[] valores = new int[5];

        try {
            valores[5] = 10;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Capturada una excepción ESPECÍFICA: "
                    + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        try {
            valores[5] = 10;
        } catch (Exception e) {
            // Solo con fines demostrativos: en el cajero no se usa catch (Exception e).
            System.out.println("Capturada como excepción GENÉRICA (superclase): "
                    + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        try {
            String texto = null;
            texto.length();
        } catch (Exception e) {
            // Solo con fines demostrativos: en el cajero no se usa catch (Exception e).
            System.out.println("El mismo bloque genérico atrapó un error distinto al esperado: "
                    + e.getClass().getSimpleName()
                    + "; este mensaje técnico no le sirve al usuario: " + e.getMessage());
        }

        System.out.println("Conclusión: la captura específica permite dar un mensaje preciso y reaccionar distinto a cada error.");
        System.out.println("La genérica atrapa todo, incluso errores de programación que deberían corregirse; por eso se evita en el cajero.");
    }

    /**
     * Muestra un error de sistema, uno de validación de aplicación y uno de
     * regla de negocio del cajero, capturando cada excepción por su tipo.
     */
    public static void demostrarNivelesDeExcepciones() {
        // En Java, NullReferenceException e IndexOutOfRangeException de la consigna
        // corresponden a NullPointerException y ArrayIndexOutOfBoundsException.
        try {
            String texto = null;
            texto.length();
        } catch (NullPointerException e) {
            imprimirExcepcion("Sistema", e);
        }

        try {
            int divisor = 0;
            int resultado = 10 / divisor;
            System.out.println(resultado);
        } catch (ArithmeticException e) {
            imprimirExcepcion("Sistema", e);
        }

        try {
            Validador.parsearEntero("abc", "monto");
        } catch (DatoInvalidoException e) {
            imprimirExcepcion("Aplicación", e);
        }

        try {
            Validador.parsearFecha("31/02/2026");
        } catch (FechaInvalidaException e) {
            imprimirExcepcion("Aplicación", e);
        }

        try {
            CuentaCorriente cuenta = new CuentaCorriente("Olga Mendez", 10000);
            cuenta.cargar(50000);
        } catch (SaldoInsuficienteException e) {
            imprimirExcepcion("Negocio", e);
        }

        try {
            throw new CuentaNoEncontradaException("La cuenta N° 9 no existe.");
        } catch (CuentaNoEncontradaException e) {
            imprimirExcepcion("Negocio", e);
        }
    }

    /**
     * Ejecuta un bloque sin error y otro que lanza una excepción de validación
     * para demostrar que {@code finally} se ejecuta en ambos casos.
     */
    public static void demostrarOrdenTryCatchFinally() {
        try {
            System.out.println("try: inicio");
            System.out.println("try: sin error");
        } catch (DatoInvalidoException e) {
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally: siempre se ejecuta");
        }

        try {
            System.out.println("try: inicio");
            Validador.parsearEntero("abc", "monto");
        } catch (DatoInvalidoException e) {
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally: siempre se ejecuta");
        }
    }

    /**
     * Compara las respuestas de una validación de monto incorrecta y correcta,
     * y de dos reglas para comprobar si el saldo alcanza.
     */
    public static void demostrarErroresLogicos() {
        int monto = 0;
        System.out.println("Validación de monto 0 con error (>= 0): "
                + esMontoValidoConError(monto));
        System.out.println("Validación de monto 0 correcta (> 0): " + esMontoValido(monto));

        int saldo = 10000;
        int cargo = 10000;
        System.out.println("Saldo igual al cargo con error (> cargo): "
                + alcanzaSaldoConError(saldo, cargo));
        System.out.println("Saldo igual al cargo correcto (>= cargo): " + alcanzaSaldo(saldo, cargo));
    }

    /**
     * Imprime el nivel, el tipo concreto de excepción y su mensaje.
     *
     * @param nivel nivel donde se origina el error
     * @param excepcion excepción capturada
     */
    private static void imprimirExcepcion(String nivel, RuntimeException excepcion) {
        System.out.println("[" + nivel + "] " + excepcion.getClass().getSimpleName()
                + ": " + excepcion.getMessage());
    }

    /**
     * Valida un monto con una condición incorrecta que permite cero.
     *
     * @param monto monto que se valida
     * @return true si el monto es mayor o igual a cero
     */
    private static boolean esMontoValidoConError(int monto) {
        // Error lógico frecuente al validar montos: con >= se acepta el 0. El compilador no lo detecta porque el código es válido.
        return monto >= 0;
    }

    /**
     * Valida que el monto sea mayor que cero.
     *
     * @param monto monto que se valida
     * @return true si el monto es positivo
     */
    private static boolean esMontoValido(int monto) {
        return monto > 0;
    }

    /**
     * Comprueba con una condición incorrecta si el saldo supera el cargo.
     *
     * @param saldo saldo disponible
     * @param cargo monto del cargo
     * @return true si el saldo es estrictamente mayor que el cargo
     */
    private static boolean alcanzaSaldoConError(int saldo, int cargo) {
        return saldo > cargo;
    }

    /**
     * Comprueba si el saldo es igual o superior al cargo.
     *
     * @param saldo saldo disponible
     * @param cargo monto del cargo
     * @return true si el saldo alcanza para cubrir el cargo
     */
    private static boolean alcanzaSaldo(int saldo, int cargo) {
        return saldo >= cargo;
    }

}
