/**
 * Excepcion lanzada cuando se intenta programar una funcion en una sala y horario ya ocupados.
 */
public class ConflictoHorarioException extends Exception {
    public ConflictoHorarioException(String mensaje) {
        super(mensaje);
    }
}
