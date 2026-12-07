/**
 * Excepcion lanzada cuando no se encuentra un cine, sala o pelicula solicitada.
 */
public class EntidadNoEncontradaException extends Exception {
    public EntidadNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
