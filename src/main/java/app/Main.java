package app;

import cuentas.Abono;
import cuentas.Cargo;
import cuentas.CuentaCorriente;
import cuentas.CuentaNoEncontradaException;
import cuentas.Movimiento;
import cuentas.SaldoInsuficienteException;
import excepciones.DatoInvalidoException;
import excepciones.ExcepcionNegocio;
import excepciones.FechaInvalidaException;
import excepciones.Validador;

import java.time.LocalDate;

/**
 * Clase principal del proyecto: aquí se ejecuta el programa.
 */
public class Main {

    /**
     * Ejecuta los casos de prueba y luego inicia el menú interactivo del cajero.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("===== CASOS DE PRUEBA =====");
        casosConstructores();
        casosSetters();
        casosOperaciones();
        casosToString();
        casosMovimientos();
        casosRegistroMovimientos();
        casosLibreriaExcepciones();
        casosExcepcionesCuenta();
        casosCuentaNoEncontrada();
        casosDemostraciones();
        casosPruebasDeUsuario();

        Cajero cajero = new Cajero();
        cajero.iniciar();
    }

    /**
     * Ejecuta los casos 1 a 3 para demostrar los constructores de la cuenta.
     */
    private static void casosConstructores() {
        // Caso 1: cuenta creada solo con titular (usa el constructor 1)
        CuentaCorriente cuenta1 = new CuentaCorriente("Olga Mendez");
        System.out.println("Cuenta 1 -> Titular: " + cuenta1.getTitular()
                + " | Saldo: " + cuenta1.getSaldo());

        // Caso 2: cuenta creada con titular y saldo inicial (usa el constructor 2)
        CuentaCorriente cuenta2 = new CuentaCorriente("Juan Pérez", 50000);
        System.out.println("Cuenta 2 -> Titular: " + cuenta2.getTitular()
                + " | Saldo: " + cuenta2.getSaldo());

        // Caso 3: rechazar un saldo inicial negativo.
        System.out.println("--- Caso 3: rechazar un saldo inicial negativo ---");
        try {
            new CuentaCorriente("Ana Rojas", -10000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
            System.out.println("La cuenta de Ana Rojas no se creó: un saldo inicial negativo se rechaza.");
        }
    }

    /**
     * Ejecuta los casos 4 a 6 para demostrar la actualización y validación de atributos.
     */
    private static void casosSetters() {
        CuentaCorriente cuenta2 = new CuentaCorriente("Juan Pérez", 50000);

        // Caso 4: cambiar el titular con setTitular
        System.out.println("--- Caso 4: cambiar el titular con setTitular ---");
        System.out.println(cuenta2);
        cuenta2.setTitular("María Soto");
        System.out.println(cuenta2);

        // Caso 5: asignar un saldo válido con setSaldo
        System.out.println("--- Caso 5: asignar un saldo válido con setSaldo ---");
        System.out.println(cuenta2);
        cuenta2.setSaldo(75000);
        System.out.println(cuenta2);

        // Caso 6: rechazar un saldo negativo sin modificar la cuenta.
        System.out.println("--- Caso 6: asignar un saldo negativo con setSaldo ---");
        try {
            cuenta2.setSaldo(-20000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        System.out.println(cuenta2);
    }

    /**
     * Ejecuta los casos 7 a 12 para demostrar las operaciones del cajero.
     */
    private static void casosOperaciones() {
        CuentaCorriente cuenta4 = new CuentaCorriente("Pedro Lagos", 100000);

        // Caso 7: abonar una cantidad válida
        System.out.println("--- Caso 7: abonar 25000 ---");
        System.out.println(cuenta4);
        cuenta4.abonar(25000);
        System.out.println(cuenta4);

        // Caso 8: intentar abonar una cantidad negativa
        System.out.println("--- Caso 8: abonar -5000 ---");
        System.out.println(cuenta4);
        try {
            cuenta4.abonar(-5000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        System.out.println(cuenta4);

        // Caso 9: cargar una cantidad válida
        System.out.println("--- Caso 9: cargar 30000 ---");
        System.out.println(cuenta4);
        cuenta4.cargar(30000);
        System.out.println(cuenta4);

        // Caso 10: cargar más que el saldo disponible y conservar el saldo.
        System.out.println("--- Caso 10: cargar 500000, más de lo disponible: se rechaza ---");
        System.out.println(cuenta4);
        try {
            cuenta4.cargar(500000);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        System.out.println(cuenta4);

        // Caso 11: abonar y cargar una cantidad con comisión
        System.out.println("--- Caso 11: abonar 50000 y cargar 10000 con comisión de 500 ---");
        System.out.println(cuenta4);
        cuenta4.abonar(50000);
        System.out.println(cuenta4);
        cuenta4.cargar(10000, 500);
        System.out.println(cuenta4);

        // Caso 12: intentar cargar una cantidad negativa
        System.out.println("--- Caso 12: cargar -1000 ---");
        System.out.println(cuenta4);
        try {
            cuenta4.cargar(-1000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        System.out.println(cuenta4);
    }

    /**
     * Ejecuta el caso 13 para mostrar la sobrescritura y la sobrecarga de toString.
     */
    private static void casosToString() {
        System.out.println("--- Caso 13: toString sobrescrito y toString sobrecargado ---");
        CuentaCorriente cuenta = new CuentaCorriente("Pedro Lagos", 39500);
        System.out.println(cuenta.toString());
        System.out.println(cuenta.toString("CLP"));
        System.out.println(cuenta.toString(""));
    }

    /**
     * Ejecuta los casos 14 a 18 para demostrar la jerarquía de movimientos.
     */
    private static void casosMovimientos() {
        LocalDate fecha = LocalDate.of(2026, 11, 20);

        // Caso 14: crear e imprimir un abono
        System.out.println("--- Caso 14: crear un abono ---");
        Abono abono = new Abono(fecha, 25000);
        System.out.println(abono);

        // Caso 15: crear e imprimir un cargo sin comisión
        System.out.println("--- Caso 15: crear un cargo sin comisión ---");
        Cargo cargoSinComision = new Cargo(fecha, 10000);
        System.out.println(cargoSinComision);

        // Caso 16: crear e imprimir un cargo con comisión
        System.out.println("--- Caso 16: crear un cargo con comisión ---");
        Cargo cargoConComision = new Cargo(fecha, 20000, 500);
        System.out.println(cargoConComision);

        // Caso 17: aplicar distintos movimientos mediante polimorfismo
        System.out.println("--- Caso 17: aplicar movimientos mediante polimorfismo ---");
        Movimiento[] movimientos = {abono, cargoSinComision, cargoConComision};
        Integer saldo = 100000;
        for (Movimiento movimiento : movimientos) {
            saldo = movimiento.aplicarA(saldo);
            System.out.println(movimiento + " | Saldo resultante: " + saldo);
        }

        // Caso 18: intentar crear un abono con monto inválido
        System.out.println("--- Caso 18: crear un abono con monto inválido ---");
        try {
            new Abono(fecha, -5000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }

    /**
     * Ejecuta los casos 19 a 24 para demostrar el registro encapsulado de movimientos.
     */
    private static void casosRegistroMovimientos() {
        // Caso 19: consultar los movimientos de una cuenta nueva
        System.out.println("--- Caso 19: consultar movimientos de una cuenta nueva ---");
        CuentaCorriente cuenta = new CuentaCorriente("Olga Mendez", 100000);
        cuenta.imprimirMovimientos();

        // Caso 20: registrar abonos y cargos
        System.out.println("--- Caso 20: registrar movimientos válidos ---");
        cuenta.abonar(25000);
        cuenta.cargar(10000);
        cuenta.cargar(20000, 500);
        System.out.println(cuenta);
        cuenta.imprimirMovimientos();

        // Caso 21: rechazar operaciones inválidas sin registrarlas
        System.out.println("--- Caso 21: rechazar movimientos inválidos ---");
        try {
            cuenta.abonar(-5000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        try {
            cuenta.cargar(0);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        System.out.println("Cantidad de movimientos: " + cuenta.getCantidadMovimientos());
        cuenta.imprimirMovimientos();

        // Caso 22: conservar solamente los 10 últimos movimientos
        System.out.println("--- Caso 22: conservar los 10 últimos movimientos ---");
        for (int i = 1; i <= 9; i++) {
            cuenta.abonar(i * 1000);
        }
        System.out.println("Cantidad de movimientos: " + cuenta.getCantidadMovimientos());
        System.out.println("Saldo: " + cuenta.getSaldo());
        cuenta.imprimirMovimientos();

        // Caso 23: demostrar que getMovimientos devuelve una copia
        System.out.println("--- Caso 23: proteger el registro mediante una copia ---");
        Movimiento[] copiaMovimientos = cuenta.getMovimientos();
        copiaMovimientos[0] = null;
        System.out.println("Posición 0 de la copia: " + copiaMovimientos[0]);
        System.out.println("Registro original de la cuenta:");
        cuenta.imprimirMovimientos();

        // Caso 24: resumir los movimientos registrados
        System.out.println("--- Caso 24: resumir movimientos ---");
        cuenta.imprimirResumenMovimientos();
    }

    /**
     * Ejecuta los casos 25 a 32 para demostrar la librería de excepciones.
     */
    private static void casosLibreriaExcepciones() {
        // Caso 25: convertir un entero válido
        System.out.println("--- Caso 25: convertir un entero válido ---");
        System.out.println(Validador.parsearEntero("150", "monto"));

        // Caso 26: rechazar un texto que no es un número entero
        System.out.println("--- Caso 26: rechazar un entero inválido ---");
        try {
            Validador.parsearEntero("abc", "monto");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
            System.out.println("Causa original: " + e.getCause().getClass().getSimpleName());
        }

        // Caso 27: rechazar un entero que no es positivo
        System.out.println("--- Caso 27: rechazar un entero no positivo ---");
        try {
            Validador.parsearEnteroPositivo("-500", "monto");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Caso 28: convertir una fecha válida
        System.out.println("--- Caso 28: convertir una fecha válida ---");
        LocalDate fecha = Validador.parsearFecha("05/12/2026");
        System.out.println(Validador.formatearFecha(fecha));

        // Caso 29: rechazar una fecha inexistente
        System.out.println("--- Caso 29: rechazar una fecha inexistente ---");
        try {
            Validador.parsearFecha("31/02/2026");
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Caso 30: rechazar una fecha con formato incorrecto
        System.out.println("--- Caso 30: rechazar un formato de fecha incorrecto ---");
        try {
            Validador.parsearFecha("2026-12-05");
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Caso 31: rechazar un texto obligatorio en blanco
        System.out.println("--- Caso 31: rechazar un texto obligatorio en blanco ---");
        try {
            Validador.validarTextoObligatorio("   ", "titular");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Caso 32: la jerarquía permite capturar distintos errores con su superclase.
        System.out.println("--- Caso 32: capturar excepciones con la superclase ---");
        try {
            Validador.parsearEntero("abc", "monto");
        } catch (ExcepcionNegocio e) {
            System.out.println("Capturada como ExcepcionNegocio: "
                    + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
        try {
            Validador.parsearFecha("31/02/2026");
        } catch (ExcepcionNegocio e) {
            System.out.println("Capturada como ExcepcionNegocio: "
                    + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }

    /**
     * Ejecuta los casos 33 a 37 para demostrar las excepciones propias de la cuenta.
     */
    private static void casosExcepcionesCuenta() {
        CuentaCorriente cuenta = new CuentaCorriente("Gerson Osterlund", 10000,
                Validador.parsearFecha("01/12/2026"));

        // Caso 33: rechazar una carga superior al saldo sin registrar movimiento.
        System.out.println("--- Caso 33: rechazar una carga superior al saldo ---");
        try {
            cuenta.cargar(20000);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        System.out.println(cuenta);
        cuenta.imprimirMovimientos();

        // Caso 34: permitir una carga que consume exactamente todo el saldo.
        System.out.println("--- Caso 34: cargar exactamente el saldo disponible ---");
        cuenta.cargar(10000, Validador.parsearFecha("01/12/2026"));
        System.out.println(cuenta);

        // Caso 35: registrar un abono con una fecha explícita.
        System.out.println("--- Caso 35: abonar con una fecha específica ---");
        cuenta.abonar(15000, Validador.parsearFecha("05/12/2026"));
        cuenta.imprimirMovimientos();

        // Caso 36: consultar el primer movimiento y rechazar un número fuera de rango.
        System.out.println("--- Caso 36: consultar movimientos por número ---");
        System.out.println("Primer movimiento: " + cuenta.getMovimiento(1));
        try {
            cuenta.getMovimiento(15);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        System.out.println(cuenta);

        // Caso 37: la excepción propia del cajero también pertenece a la jerarquía.
        System.out.println("--- Caso 37: capturar la excepción propia como ExcepcionNegocio ---");
        try {
            cuenta.cargar(999999);
        } catch (ExcepcionNegocio e) {
            System.out.println("Capturada como ExcepcionNegocio: "
                    + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
        System.out.println(cuenta);
    }

    /**
     * Ejecuta el caso 38 para demostrar la excepción de cuenta inexistente.
     */
    private static void casosCuentaNoEncontrada() {
        System.out.println("--- Caso 38: cuenta no encontrada ---");
        try {
            // El Cajero lanza esta excepción al seleccionar una cuenta inexistente.
            throw new CuentaNoEncontradaException("La cuenta N° 9 no existe.");
        } catch (CuentaNoEncontradaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }

    /**
     * Ejecuta los casos 39 a 42 sobre errores y manejo de excepciones.
     */
    private static void casosDemostraciones() {
        System.out.println("--- Caso 39: errores lógicos ---");
        DemostracionErrores.demostrarErroresLogicos();

        System.out.println("--- Caso 40: captura genérica frente a específica ---");
        DemostracionErrores.compararCapturaGenericaYEspecifica();

        System.out.println("--- Caso 41: niveles de excepciones ---");
        DemostracionErrores.demostrarNivelesDeExcepciones();

        System.out.println("--- Caso 42: orden de ejecución de try/catch/finally ---");
        DemostracionErrores.demostrarOrdenTryCatchFinally();
    }

    /**
     * Ejecuta los casos 43 a 46 con entradas típicas de las pruebas de usuario.
     */
    private static void casosPruebasDeUsuario() {
        System.out.println("--- Caso 43: validar titular con letras y espacios ---");
        try {
            new CuentaCorriente("1");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        try {
            new CuentaCorriente("Ana2");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        CuentaCorriente cuentaValida = new CuentaCorriente("María José Núñez", 1000);
        System.out.println(cuentaValida);

        System.out.println("--- Caso 44: rechazar un movimiento anterior al último ---");
        CuentaCorriente cuenta = new CuentaCorriente("Luis Vera", 50000,
                Validador.parsearFecha("01/12/2026"));
        cuenta.abonar(1000, Validador.parsearFecha("05/12/2026"));
        try {
            cuenta.abonar(1000, Validador.parsearFecha("01/12/2026"));
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        System.out.println(cuenta);
        cuenta.imprimirMovimientos();

        System.out.println("--- Caso 45: rechazar un movimiento con fecha futura ---");
        try {
            cuenta.abonar(1000, LocalDate.now().plusDays(1));
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 46: validar saldo suficiente antes del cargo ---");
        try {
            cuenta.validarSaldoSuficiente(60000, 0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        cuenta.validarSaldoSuficiente(40000, 500);
        System.out.println("El saldo alcanza para cargar 40500");

        // Caso 47: rechazar un abono que desbordaría el saldo y no registrarlo.
        System.out.println("--- Caso 47: rechazar un abono que supera el saldo máximo ---");
        CuentaCorriente cuentaAna = new CuentaCorriente("Ana Soto", Integer.MAX_VALUE - 100);
        try {
            cuentaAna.abonar(1000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
            System.out.println("Causa original: " + e.getCause().getClass().getSimpleName());
        }
        System.out.println(cuentaAna);
        cuentaAna.imprimirMovimientos();

        // Caso 48: permitir un abono que mantiene el saldo dentro del máximo.
        System.out.println("--- Caso 48: permitir un abono dentro del saldo máximo ---");
        cuentaAna.abonar(50);
        System.out.println(cuentaAna);

        // Caso 49: distinguir un entero demasiado grande de un texto no numérico.
        System.out.println("--- Caso 49: validar un número entero demasiado grande ---");
        try {
            Validador.parsearEntero("9999999999", "monto");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        try {
            Validador.parsearEntero("12a", "monto");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Caso 50: normalizar los espacios repetidos del titular.
        System.out.println("--- Caso 50: reducir espacios repetidos en el titular ---");
        CuentaCorriente cuentaJose = new CuentaCorriente("José   María", 1000);
        System.out.println(cuentaJose);

        // Caso 51: rechazar un movimiento anterior a la fecha de apertura.
        System.out.println("--- Caso 51: rechazar un movimiento anterior a la apertura ---");
        CuentaCorriente cuentaPedro = new CuentaCorriente("Pedro Soto", 5000,
                Validador.parsearFecha("10/12/2026"));
        try {
            cuentaPedro.abonar(1000, Validador.parsearFecha("05/12/2026"));
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Caso 52: validar anticipadamente otro abono que desbordaría el saldo.
        System.out.println("--- Caso 52: validar un abono antes de solicitar la fecha ---");
        try {
            cuentaAna.validarAbonoPosible(1000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
            System.out.println("Causa original: " + e.getCause().getClass().getSimpleName());
        }
    }
}
