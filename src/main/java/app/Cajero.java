package app;

import cuentas.CuentaCorriente;
import excepciones.ExcepcionNegocio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Gestiona las cuentas y la interacción del cajero automático por consola.
 */
public class Cajero {

    // ===== ATRIBUTOS =====
    private final List<CuentaCorriente> cuentas;
    private final Scanner scanner;

    /**
     * Crea el cajero con dos cuentas de ejemplo y prepara la lectura por consola.
     */
    public Cajero() {
        cuentas = new ArrayList<>();
        cuentas.add(new CuentaCorriente("Olga Mendez", 100000));
        cuentas.add(new CuentaCorriente("Gerson Osterlund", 50000));
        scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú del cajero y ejecuta las opciones hasta que se elige salir.
     */
    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("===== CAJERO AUTOMÁTICO =====");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Listar cuentas");
            System.out.println("3. Abonar");
            System.out.println("4. Cargar");
            System.out.println("5. Cargar con comisión");
            System.out.println("6. Ver últimos movimientos");
            System.out.println("0. Salir");

            int opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1 -> crearCuenta();
                case 2 -> listarCuentas();
                case 3 -> abonar();
                case 4 -> cargar();
                case 5 -> cargarConComision();
                case 6 -> verMovimientos();
                case 0 -> {
                    System.out.println("Gracias por utilizar el cajero automático. ¡Hasta pronto!");
                    scanner.close();
                    continuar = false;
                }
                default -> System.out.println("Opción no válida");
            }
        }
    }

    /**
     * Pide los datos de una cuenta nueva y la agrega a la lista si el titular es válido.
     */
    private void crearCuenta() {
        String titular = leerTitular();
        Integer saldoInicial = leerSaldoInicial();

        CuentaCorriente cuenta = saldoInicial == null
                ? new CuentaCorriente(titular)
                : new CuentaCorriente(titular, saldoInicial);
        cuentas.add(cuenta);
        System.out.println("Cuenta creada: " + cuenta);
    }

    /**
     * Lee el titular y vuelve a solicitarlo hasta que no sea nulo ni esté en blanco.
     *
     * @return titular validado ingresado por el usuario
     */
    private String leerTitular() {
        while (true) {
            String titular = leerTexto("Ingrese el titular: ");
            if (CuentaCorriente.esTitularValido(titular)) {
                return titular;
            }
            System.out.println("El titular es obligatorio. Intente nuevamente.");
        }
    }

    /**
     * Lee un saldo inicial opcional; si no es un entero, vuelve a solicitarlo.
     *
     * @return el saldo indicado o null si se dejó el campo en blanco
     */
    private Integer leerSaldoInicial() {
        while (true) {
            String texto = leerTexto("Ingrese el saldo inicial (deje en blanco para usar 0): ");
            if (texto.isBlank()) {
                return null;
            }
            try {
                return Integer.valueOf(texto.trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido o deje el campo en blanco.");
            }
        }
    }

    /**
     * Muestra todas las cuentas con su número y representación textual.
     */
    private void listarCuentas() {
        if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas registradas.");
            return;
        }
        for (int i = 0; i < cuentas.size(); i++) {
            System.out.println((i + 1) + ". " + cuentas.get(i));
        }
    }

    /**
     * Abona un monto válido a la cuenta seleccionada e informa el resultado.
     */
    private void abonar() {
        CuentaCorriente cuenta = seleccionarCuenta();
        int monto = leerEntero("Ingrese el monto a abonar: ");
        try {
            cuenta.abonar(monto);
            System.out.println("Operación realizada");
            System.out.println(cuenta);
        } catch (ExcepcionNegocio e) {
            System.out.println("Operación rechazada: " + e.getMessage());
        }
    }

    /**
     * Carga un monto válido de la cuenta seleccionada e informa el resultado.
     */
    private void cargar() {
        CuentaCorriente cuenta = seleccionarCuenta();
        int monto = leerEntero("Ingrese el monto a cargar: ");
        try {
            cuenta.cargar(monto);
            System.out.println("Operación realizada");
            System.out.println(cuenta);
        } catch (ExcepcionNegocio e) {
            System.out.println("Operación rechazada: " + e.getMessage());
        }
    }

    /**
     * Carga un monto y una comisión válidos de la cuenta seleccionada.
     */
    private void cargarConComision() {
        CuentaCorriente cuenta = seleccionarCuenta();
        int monto = leerEntero("Ingrese el monto a cargar: ");
        int comision = leerEntero("Ingrese la comisión: ");
        try {
            cuenta.cargar(monto, comision);
            System.out.println("Operación realizada");
            System.out.println(cuenta);
        } catch (ExcepcionNegocio e) {
            System.out.println("Operación rechazada: " + e.getMessage());
        }
    }

    /**
     * Selecciona una cuenta y muestra sus movimientos junto con un resumen.
     */
    private void verMovimientos() {
        CuentaCorriente cuenta = seleccionarCuenta();
        cuenta.imprimirMovimientos();
        // Evita repetir "No hay movimientos registrados." cuando la cuenta está vacía.
        if (cuenta.getCantidadMovimientos() > 0) {
            cuenta.imprimirResumenMovimientos();
        }
    }

    /**
     * Muestra las cuentas y vuelve a solicitar el número hasta seleccionar una existente.
     *
     * @return la cuenta seleccionada
     */
    private CuentaCorriente seleccionarCuenta() {
        listarCuentas();
        while (true) {
            int numero = leerEntero("Seleccione el número de cuenta: ");
            if (numero >= 1 && numero <= cuentas.size()) {
                return cuentas.get(numero - 1);
            }
            System.out.println("Número de cuenta no válido. Intente nuevamente.");
        }
    }

    /**
     * Lee una línea de texto después de mostrar un mensaje.
     *
     * @param mensaje texto que se muestra antes de leer
     * @return texto ingresado por el usuario
     */
    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    /**
     * Lee un número entero y vuelve a preguntar ante una entrada no numérica.
     *
     * @param mensaje texto que se muestra antes de leer
     * @return número entero ingresado por el usuario
     */
    private int leerEntero(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Ingrese un número entero.");
            }
        }
    }
}
