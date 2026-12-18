package excepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Proporciona métodos estáticos para validar y convertir datos de entrada.
 */
public final class Validador {

    // ===== ATRIBUTOS =====

    // El modo estricto rechaza fechas inexistentes como 31/02/2026, en vez de
    // convertirlas en otra fecha; el modo estricto requiere "uuuu" para el año.
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    // ===== CONSTRUCTORES =====

    private Validador() {
    }

    // ===== MÉTODOS =====

    /**
     * Valida que el texto no sea nulo ni esté en blanco y elimina espacios
     * en sus extremos.
     *
     * @param texto texto que se validará
     * @param campo nombre del campo para el mensaje de error
     * @return texto sin espacios en los extremos
     * @throws DatoInvalidoException si el texto es nulo o está en blanco
     */
    public static String validarTextoObligatorio(String texto, String campo) {
        if (texto == null || texto.isBlank()) {
            throw new DatoInvalidoException("El campo " + campo + " es obligatorio.");
        }
        return texto.trim();
    }

    /**
     * Comprueba que el texto contenga únicamente letras y espacios.
     * Acepta letras acentuadas y la ñ.
     *
     * @param texto texto que se comprobará
     * @return true si contiene solo letras y espacios; false si es nulo o contiene otro carácter
     */
    public static boolean contieneSoloLetrasYEspacios(String texto) {
        if (texto == null) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (!Character.isLetter(caracter) && caracter != ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     * Valida que el titular contenga únicamente letras y espacios.
     * Solo se admiten letras (incluidas tildes y ñ) y espacios; se rechazan
     * apóstrofos y guiones. Los espacios repetidos se dejan en uno.
     *
     * @param texto texto que se validará
     * @param campo nombre del campo para el mensaje de error
     * @return texto sin espacios en los extremos y con los espacios repetidos reducidos
     * @throws DatoInvalidoException si el texto está vacío o contiene caracteres que no son letras ni espacios
     */
    public static String validarSoloLetras(String texto, String campo) {
        String textoValidado = validarTextoObligatorio(texto, campo);
        if (!contieneSoloLetrasYEspacios(textoValidado)) {
            throw new DatoInvalidoException("El campo " + campo
                    + " solo puede contener letras y espacios. Se ingresó: '" + texto + "'");
        }
        StringBuilder textoNormalizado = new StringBuilder();
        for (int i = 0; i < textoValidado.length(); i++) {
            char caracter = textoValidado.charAt(i);
            if (caracter != ' ' || textoNormalizado.length() == 0
                    || textoNormalizado.charAt(textoNormalizado.length() - 1) != ' ') {
                textoNormalizado.append(caracter);
            }
        }
        return textoNormalizado.toString();
    }

    /**
     * Valida y convierte un texto a un número entero.
     *
     * @param texto texto que se convertirá
     * @param campo nombre del campo para el mensaje de error
     * @return número entero convertido
     * @throws DatoInvalidoException si el texto es obligatorio, no representa un entero o supera el máximo permitido
     */
    public static int parsearEntero(String texto, String campo) {
        String textoValidado = validarTextoObligatorio(texto, campo);
        try {
            return Integer.parseInt(textoValidado);
        } catch (NumberFormatException e) {
            if (esSoloDigitos(textoValidado)) {
                throw new DatoInvalidoException("El campo " + campo + " supera el máximo permitido ("
                        + Integer.MAX_VALUE + "). Se ingresó: '" + texto + "'", e);
            }
            throw new DatoInvalidoException(
                    "El campo " + campo + " debe ser un número entero. Se ingresó: '" + texto + "'", e);
        }
    }

    /**
     * Comprueba que el texto contenga dígitos y, opcionalmente, un signo menos inicial.
     *
     * @param texto texto que se comprobará
     * @return true si contiene uno o más dígitos con un signo menos opcional al inicio
     */
    private static boolean esSoloDigitos(String texto) {
        int inicio = 0;
        if (texto.startsWith("-")) {
            inicio = 1;
        }
        if (inicio == texto.length()) {
            return false;
        }
        for (int i = inicio; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Valida y convierte un texto a un entero mayor que cero.
     *
     * @param texto texto que se convertirá
     * @param campo nombre del campo para el mensaje de error
     * @return número entero positivo
     * @throws DatoInvalidoException si el texto no representa un entero mayor que cero
     */
    public static int parsearEnteroPositivo(String texto, String campo) {
        int numero = parsearEntero(texto, campo);
        if (numero <= 0) {
            throw new DatoInvalidoException(
                    "El campo " + campo + " debe ser mayor que 0. Se ingresó: " + numero);
        }
        return numero;
    }

    /**
     * Valida y convierte un texto a un entero no negativo.
     *
     * @param texto texto que se convertirá
     * @param campo nombre del campo para el mensaje de error
     * @return número entero no negativo
     * @throws DatoInvalidoException si el texto no representa un entero no negativo
     */
    public static int parsearEnteroNoNegativo(String texto, String campo) {
        int numero = parsearEntero(texto, campo);
        if (numero < 0) {
            throw new DatoInvalidoException(
                    "El campo " + campo + " no puede ser negativo. Se ingresó: " + numero);
        }
        return numero;
    }

    /**
     * Valida que el valor no sea nulo y sea mayor que cero.
     *
     * @param valor valor que se validará
     * @param campo nombre del campo para el mensaje de error
     * @throws DatoInvalidoException si el valor es nulo o menor o igual a cero
     */
    public static void validarPositivo(Integer valor, String campo) {
        if (valor == null || valor <= 0) {
            throw new DatoInvalidoException("El campo " + campo + " debe ser mayor que 0.");
        }
    }

    /**
     * Valida y convierte una fecha en formato {@code DD/MM/YYYY}.
     *
     * @param texto fecha que se convertirá
     * @return fecha convertida
     * @throws FechaInvalidaException si la fecha está vacía, no existe o no tiene el formato esperado
     */
    public static LocalDate parsearFecha(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new FechaInvalidaException("La fecha es obligatoria. Use el formato DD/MM/YYYY.");
        }
        try {
            return LocalDate.parse(texto.trim(), FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            throw new FechaInvalidaException(
                    "La fecha '" + texto + "' no es válida. Use una fecha real con el formato DD/MM/YYYY.", e);
        }
    }

    /**
     * Formatea una fecha como {@code dd/MM/yyyy}.
     *
     * @param fecha fecha que se formateará
     * @return fecha formateada
     * @throws FechaInvalidaException si la fecha es nula
     */
    public static String formatearFecha(LocalDate fecha) {
        if (fecha == null) {
            throw new FechaInvalidaException("La fecha es obligatoria.");
        }
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
}
