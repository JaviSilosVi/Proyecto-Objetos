/**
 * Implementación de pago mediante transferencia bancaria o CLABE.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class TransferenciaElectronica implements MetodoDePago {
    private String cuentaBancaria;

    /**
     * Constructor de la clase TransferenciaElectronica.
     *
     * @param cuentaBancaria Número de cuenta o CLABE bancaria.
     */
    public TransferenciaElectronica(String cuentaBancaria) {
        this.cuentaBancaria = cuentaBancaria;
    }

    /**
     * Obtiene la cuenta bancaria registrada.
     *
     * @return Número de cuenta o CLABE.
     */
    public String getCuentaBancaria() {
        return cuentaBancaria;
    }

    /**
     * Establece una nueva cuenta bancaria.
     *
     * @param cuentaBancaria Nueva cuenta o CLABE.
     */
    public void setCuentaBancaria(String cuentaBancaria) {
        this.cuentaBancaria = cuentaBancaria;
    }

    /**
     * Procesa el pago validando monto positivo y longitud mínima de cuenta bancaria.
     *
     * @param monto Cantidad a transferir.
     * @return true si la transferencia fue aprobada, false en caso contrario.
     */
    @Override
    public boolean procesarPago(double monto) {
        if (monto > 0) {
            if (this.cuentaBancaria != null) {
                if (this.cuentaBancaria.length() >= 8) {
                    System.out.println("Pago de $" + monto + " aprobado mediante transferencia a cuenta " + this.cuentaBancaria);
                    return true;
                } else {
                    System.out.println("Numero de cuenta bancaria invalido");
                    return false;
                }
            } else {
                System.out.println("no se ingreso la cuenta bancaria ");
                return false;
            }
        } else {
            System.out.println("El monto a pagar debe ser mayor a 0 pesos");
            return false;
        }
    }
}
