package excepciones;

/**
 * Indica que una fecha no existe o no tiene el formato esperado
 * {@code DD/MM/YYYY}.
 */
public class FechaInvalidaException extends ExcepcionNegocio {

    // ===== CONSTRUCTORES =====

    /**
     * Crea una excepción para una fecha inválida.
     *
     * @param mensaje descripción del error
     */
    public FechaInvalidaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea una excepción para una fecha inválida con su causa original.
     *
     * @param mensaje descripción del error
     * @param causa excepción que originó el error
     */
    public FechaInvalidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
