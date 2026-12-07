/**
 * Implementación de pago mediante cuenta de PayPal.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Paypal implements MetodoDePago {
    private String correo;

    /**
     * Constructor de la clase Paypal.
     *
     * @param correo Correo electrónico asociado a la cuenta de PayPal.
     */
    public Paypal(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene el correo electrónico registrado.
     *
     * @return Correo de PayPal.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Actualiza el correo electrónico de PayPal.
     *
     * @param correo Nuevo correo electrónico.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Procesa el pago validando que el monto sea mayor a cero y el correo contenga '@'.
     *
     * @param monto Cantidad a cobrar.
     * @return true si el pago es aprobado, false en caso contrario.
     */
    @Override
    public boolean procesarPago(double monto) {
        if (monto > 0) {
            if (this.correo != null) {
                if (this.correo.contains("@")) {
                    System.out.println("Pago de $" + monto + " aprobado con la cuenta Paypal: " + this.correo);
                    return true;
                } else {
                    System.out.println("Correo de Paypal invalido.");
                    return false;
                }
            } else {
                System.out.println("no se especifico el correo");
                return false;
            }
        } else {
            System.out.println("El monto a pagar debe ser mayor a 0 pesos ");
            return false;
        }
    }
}
