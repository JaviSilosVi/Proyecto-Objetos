/**
 * Implementación de pago mediante tarjeta de crédito.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class TarjetaCredito implements MetodoDePago {
    private String numeroTarjeta;

    /**
     * Constructor de la clase TarjetaCredito.
     *
     * @param numeroTarjeta Número de tarjeta de 16 dígitos.
     */
    public TarjetaCredito(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    /**
     * Obtiene el número de tarjeta registrado.
     *
     * @return Número de tarjeta.
     */
    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    /**
     * Actualiza el número de tarjeta.
     *
     * @param numeroTarjeta Nuevo número de tarjeta.
     */
    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    /**
     * Procesa el cobro validando que el monto sea positivo y la tarjeta tenga al menos 16 dígitos.
     *
     * @param monto Cantidad a cobrar.
     * @return true si el pago es aprobado.
     * @throws IllegalArgumentException Si el monto es menor o igual a 0 o el número de tarjeta es inválido.
     */
    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a pagar debe ser mayor a 0 pesos. Monto recibido: " + monto);
        }
        if (this.numeroTarjeta == null || this.numeroTarjeta.trim().length() < 16) {
            throw new IllegalArgumentException("Número de tarjeta inválido para procesar la transacción.");
        }
        System.out.println("Pago de $" + monto + " aprobado con Tarjeta terminación " + this.numeroTarjeta.substring(this.numeroTarjeta.length() - 4));
        return true;
    }
}
