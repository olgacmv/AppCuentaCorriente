package excepciones;

/**
 * Indica que un dato ingresado no cumple las reglas esperadas, por ejemplo,
 * cuando está vacío, no es numérico o contiene un número no permitido.
 */
public class DatoInvalidoException extends ExcepcionNegocio {

    // ===== CONSTRUCTORES =====

    /**
     * Crea una excepción para un dato inválido.
     *
     * @param mensaje descripción del error
     */
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea una excepción para un dato inválido con su causa original.
     *
     * @param mensaje descripción del error
     * @param causa excepción que originó el error
     */
    public DatoInvalidoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
