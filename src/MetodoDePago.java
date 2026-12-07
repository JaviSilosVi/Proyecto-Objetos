/**
 * Interfaz que define el contrato estandar para procesar pagos de boletos.
 */
public interface MetodoDePago {
    boolean procesarPago(double monto);
}
