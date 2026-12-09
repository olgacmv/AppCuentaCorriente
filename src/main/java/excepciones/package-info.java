/**
 * Librería reutilizable que centraliza las excepciones de validación y de
 * negocio, sin depender del resto del proyecto.
 *
 * <p>Clases incluidas:
 * <ul>
 *   <li>{@link excepciones.ExcepcionNegocio}: superclase de las excepciones de negocio.</li>
 *   <li>{@link excepciones.DatoInvalidoException}: indica que un dato no cumple las reglas.</li>
 *   <li>{@link excepciones.FechaInvalidaException}: indica que una fecha no es válida.</li>
 *   <li>{@link excepciones.Validador}: valida y convierte textos, números y fechas; incluye
 *       {@code contieneSoloLetrasYEspacios} y {@code validarSoloLetras} para validar nombres.</li>
 * </ul>
 *
 * <p>Para extender la librería, otro proyecto puede crear sus propias
 * excepciones de negocio heredando de {@link excepciones.ExcepcionNegocio}.
 * Para reutilizarla, copie el paquete {@code excepciones} al proyecto destino
 * o expórtelo como archivo JAR desde IntelliJ mediante
 * {@code File > Project Structure > Artifacts}.
 */
package excepciones;
