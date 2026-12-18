package app;

import cuentas.CuentaCorriente;
import cuentas.CuentaNoEncontradaException;
import cuentas.SaldoInsuficienteException;
import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import excepciones.Validador;

import java.time.LocalDate;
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
     * El recurso de entrada se cierra al finalizar el ciclo.
     */
    public void iniciar() {
        boolean continuar = true;
        try {
            while (continuar) {
                System.out.println("===== CAJERO AUTOMÁTICO =====");
                System.out.println("1. Crear cuenta");
                System.out.println("2. Listar cuentas");
                System.out.println("3. Abonar");
                System.out.println("4. Cargar");
                System.out.println("5. Cargar con comisión");
                System.out.println("6. Ver últimos movimientos");
                System.out.println("0. Salir");

                String textoOpcion = leerTexto("Seleccione una opción: ");
                int opcion;
                try {
                    opcion = Validador.parsearEntero(textoOpcion, "opción");
                } catch (DatoInvalidoException e) {
                    System.out.println("Error: " + e.getMessage());
                    continue;
                }

                switch (opcion) {
                    case 1 -> crearCuenta();
                    case 2 -> listarCuentas();
                    case 3 -> abonar();
                    case 4 -> cargar();
                    case 5 -> cargarConComision();
                    case 6 -> verMovimientos();
                    case 0 -> {
                        System.out.println("Gracias por utilizar el cajero automático. ¡Hasta pronto!");
                        continuar = false;
                    }
                    default -> System.out.println("Opción no válida");
                }
            }
        } finally {
            // El finally garantiza liberar el recurso aunque ocurra una excepción no controlada.
            scanner.close();
        }
    }

    /**
     * Pide los datos de una cuenta nueva y la agrega si sus datos son válidos.
     */
    private void crearCuenta() {
        String titular = leerTitular();
        Integer saldoInicial = leerEnteroNoNegativoOpcional(
                "Ingrese el saldo inicial (deje en blanco para usar 0): ", "saldo");
        try {
            CuentaCorriente cuenta = new CuentaCorriente(titular, saldoInicial);
            cuentas.add(cuenta);
            System.out.println("Cuenta creada: " + cuenta);
        } catch (DatoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Lee y valida el titular, volviendo a solicitarlo si está vacío o contiene caracteres no permitidos.
     *
     * @return titular validado ingresado por el usuario
     */
    private String leerTitular() {
        while (true) {
            String titular = leerTexto("Ingrese el titular: ");
            try {
                return Validador.validarSoloLetras(titular, "titular");
            } catch (DatoInvalidoException e) {
                System.out.println("Error: " + e.getMessage());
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
     * Abona un monto válido a la cuenta seleccionada.
     * El finally informa el saldo incluso si la operación es rechazada.
     */
    private void abonar() {
        CuentaCorriente cuenta = seleccionarCuenta();
        try {
            int monto = leerEnteroPositivo("Ingrese el monto a abonar: ", "monto");
            cuenta.validarAbonoPosible(monto);
            LocalDate fecha = leerFecha("Ingrese la fecha (DD/MM/YYYY, en blanco para hoy): ", cuenta);
            cuenta.abonar(monto, fecha);
            System.out.println("Operación realizada");
            System.out.println(cuenta);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Operación rechazada por regla de negocio: " + e.getMessage());
        } catch (DatoInvalidoException e) {
            System.out.println("Operación rechazada por dato inválido: " + e.getMessage());
        } catch (FechaInvalidaException e) {
            System.out.println("Operación rechazada por fecha inválida: " + e.getMessage());
        } finally {
            System.out.println("Saldo actual de " + cuenta.getTitular() + ": $" + cuenta.getSaldo());
        }
    }

    /**
     * Carga un monto válido de la cuenta seleccionada.
     * El finally informa el saldo incluso si la operación es rechazada.
     */
    private void cargar() {
        CuentaCorriente cuenta = seleccionarCuenta();
        if (cuenta.getSaldo() == 0) {
            System.out.println("La cuenta de " + cuenta.getTitular()
                    + " no tiene saldo disponible para cargos.");
            System.out.println("Saldo actual de " + cuenta.getTitular() + ": $0");
            return;
        }
        try {
            int monto = leerEnteroPositivo("Ingrese el monto a cargar: ", "monto");
            cuenta.validarSaldoSuficiente(monto, 0);
            LocalDate fecha = leerFecha("Ingrese la fecha (DD/MM/YYYY, en blanco para hoy): ", cuenta);
            cuenta.cargar(monto, fecha);
            System.out.println("Operación realizada");
            System.out.println(cuenta);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Operación rechazada por regla de negocio: " + e.getMessage());
        } catch (DatoInvalidoException e) {
            System.out.println("Operación rechazada por dato inválido: " + e.getMessage());
        } catch (FechaInvalidaException e) {
            System.out.println("Operación rechazada por fecha inválida: " + e.getMessage());
        } finally {
            System.out.println("Saldo actual de " + cuenta.getTitular() + ": $" + cuenta.getSaldo());
        }
    }

    /**
     * Carga un monto y una comisión válidos de la cuenta seleccionada.
     * El finally informa el saldo incluso si la operación es rechazada.
     */
    private void cargarConComision() {
        CuentaCorriente cuenta = seleccionarCuenta();
        if (cuenta.getSaldo() == 0) {
            System.out.println("La cuenta de " + cuenta.getTitular()
                    + " no tiene saldo disponible para cargos.");
            System.out.println("Saldo actual de " + cuenta.getTitular() + ": $0");
            return;
        }
        try {
            int monto = leerEnteroPositivo("Ingrese el monto a cargar: ", "monto");
            int comision = leerEnteroPositivo("Ingrese la comisión: ", "comisión");
            cuenta.validarSaldoSuficiente(monto, comision);
            LocalDate fecha = leerFecha("Ingrese la fecha (DD/MM/YYYY, en blanco para hoy): ", cuenta);
            cuenta.cargar(monto, comision, fecha);
            System.out.println("Operación realizada");
            System.out.println(cuenta);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Operación rechazada por regla de negocio: " + e.getMessage());
        } catch (DatoInvalidoException e) {
            System.out.println("Operación rechazada por dato inválido: " + e.getMessage());
        } catch (FechaInvalidaException e) {
            System.out.println("Operación rechazada por fecha inválida: " + e.getMessage());
        } finally {
            System.out.println("Saldo actual de " + cuenta.getTitular() + ": $" + cuenta.getSaldo());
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
     * Muestra las cuentas y vuelve a solicitar un número hasta seleccionar una existente.
     *
     * @return la cuenta seleccionada
     */
    private CuentaCorriente seleccionarCuenta() {
        listarCuentas();
        while (true) {
            String texto = leerTexto("Seleccione el número de cuenta: ");
            try {
                int numero = Validador.parsearEnteroPositivo(texto, "número de cuenta");
                return buscarCuenta(numero);
            } catch (DatoInvalidoException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (CuentaNoEncontradaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Busca una cuenta usando su número contado desde 1.
     *
     * @param numero número de cuenta que se desea buscar
     * @return cuenta encontrada
     * @throws CuentaNoEncontradaException si el número no corresponde a una cuenta registrada
     */
    private CuentaCorriente buscarCuenta(int numero) {
        if (numero < 1 || numero > cuentas.size()) {
            throw new CuentaNoEncontradaException("La cuenta N° " + numero + " no existe. Hay "
                    + cuentas.size() + " cuentas registradas.");
        }
        return cuentas.get(numero - 1);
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
     * Lee un entero positivo y vuelve a preguntar si el dato no es válido.
     *
     * @param mensaje mensaje que acompaña la solicitud
     * @param campo nombre del campo para la validación
     * @return entero mayor que cero
     */
    private int leerEnteroPositivo(String mensaje, String campo) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return Validador.parsearEnteroPositivo(texto, campo);
            } catch (DatoInvalidoException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Lee un entero no negativo opcional; una entrada en blanco devuelve null.
     *
     * @param mensaje mensaje que acompaña la solicitud
     * @param campo nombre del campo para la validación
     * @return entero no negativo o null si se dejó en blanco
     */
    private Integer leerEnteroNoNegativoOpcional(String mensaje, String campo) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (texto.isBlank()) {
                return null;
            }
            try {
                return Validador.parsearEnteroNoNegativo(texto, campo);
            } catch (DatoInvalidoException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Lee una fecha y valida que cumpla las reglas de la cuenta; si está en blanco usa la fecha actual.
     *
     * @param mensaje mensaje que acompaña la solicitud
     * @param cuenta cuenta para la que se validará la fecha del movimiento
     * @return fecha ingresada o la fecha actual
     */
    private LocalDate leerFecha(String mensaje, CuentaCorriente cuenta) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                LocalDate fecha = texto.isBlank() ? LocalDate.now() : Validador.parsearFecha(texto);
                cuenta.validarFechaMovimiento(fecha);
                return fecha;
            } catch (FechaInvalidaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
