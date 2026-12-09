package excepciones;

/**
 * Excepción base de todas las excepciones de esta librería. Extiende
 * {@link RuntimeException}, por lo que es una excepción no verificada:
 * el compilador no obliga a capturarla ni a declararla con {@code throws}.
 * Al ser la superclase, permite capturar todas las excepciones de negocio
 * utilizando un solo bloque {@code catch}.
 */
public abstract class ExcepcionNegocio extends RuntimeException {

    // ===== CONSTRUCTORES =====

    /**
     * Crea una excepción de negocio con un mensaje.
     *
     * @param mensaje descripción del error
     */
    protected ExcepcionNegocio(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea una excepción de negocio con un mensaje y su causa original.
     *
     * @param mensaje descripción del error
     * @param causa excepción que originó el error
     */
    protected ExcepcionNegocio(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
