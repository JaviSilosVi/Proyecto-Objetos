/**
 * Excepcion lanzada cuando se intenta vender un asiento que ya se encuentra ocupado o vendido.
 */
public class AsientoOcupadoException extends Exception {
    public AsientoOcupadoException(String mensaje) {
        super(mensaje);
    }
}
