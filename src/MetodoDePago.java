/**
 * Interfaz que define el contrato estándar para procesar pagos de boletos.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public interface MetodoDePago {

    /**
     * Procesa el cobro de un monto específico.
     *
     * @param monto Cantidad total a cobrar en pesos.
     * @return true si el pago fue aprobado, false si fue rechazado.
     */
    boolean procesarPago(double monto);
}
