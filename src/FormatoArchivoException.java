/**
 * Excepcion lanzada cuando un archivo de texto de persistencia presenta formato corrupto o incompleto.
 */
public class FormatoArchivoException extends Exception {
    public FormatoArchivoException(String mensaje) {
        super(mensaje);
    }
}
