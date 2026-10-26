package app;

// Importamos nuestra propia clase desde el package "cuentas"
import cuentas.CuentaCorriente;

/**
 * Clase principal del proyecto: aquí se ejecuta el programa.
 */
public class Main {

    public static void main(String[] args) {

        // Caso 1: cuenta creada solo con titular (usa el constructor 1)
        CuentaCorriente cuenta1 = new CuentaCorriente("Olga Mendez");
        System.out.println("Cuenta 1 -> Titular: " + cuenta1.getTitular()
                + " | Saldo: " + cuenta1.getSaldo());

        // Caso 2: cuenta creada con titular y saldo inicial (usa el constructor 2)
        CuentaCorriente cuenta2 = new CuentaCorriente("Juan Pérez", 50000);
        System.out.println("Cuenta 2 -> Titular: " + cuenta2.getTitular()
                + " | Saldo: " + cuenta2.getSaldo());

        // Caso 3: saldo inicial negativo -> la validación lo deja en 0
        CuentaCorriente cuenta3 = new CuentaCorriente("Ana Rojas", -10000);
        System.out.println("Cuenta 3 -> Titular: " + cuenta3.getTitular()
                + " | Saldo: " + cuenta3.getSaldo());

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

        // Caso 6: asignar un saldo negativo con setSaldo -> queda en 0
        System.out.println("--- Caso 6: asignar un saldo negativo con setSaldo ---");
        cuenta2.setSaldo(-20000);
        System.out.println(cuenta2);
    }
}
