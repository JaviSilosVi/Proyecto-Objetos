import java.util.List;

/**
 * Representa a un cliente del sistema de cine.
 * Hereda de Usuario y delega el procesamiento de compra de boletos a GestorVentas.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Cliente extends Usuario {

    /**
     * Constructor de la clase Cliente.
     *
     * @param nombre Nombre del cliente.
     */
    public Cliente(String nombre) {
        super(nombre);
    }

    /**
     * Realiza la compra de boletos utilizando una instancia temporal de GestorVentas.
     *
     * @param funcion Función seleccionada.
     * @param idSala Identificador de la sala.
     * @param seleccion Lista de asientos seleccionados.
     * @param metodoPago Método de pago elegido.
     * @return El objeto Boleto generado, o null si falló el pago.
     * @throws AsientoOcupadoException Si alguno de los asientos ya estaba vendido.
     */
    public Boleto comprarBoleto(Funcion funcion, String idSala, List<Asiento> seleccion, MetodoDePago metodoPago)
            throws AsientoOcupadoException {
        GestorVentas gestor = new GestorVentas();
        return gestor.realizarVenta(this, funcion, idSala, seleccion, metodoPago);
    }

    /**
     * Realiza la compra de boletos registrando la venta en el GestorVentas del sistema.
     *
     * @param funcion Función seleccionada.
     * @param idSala Identificador de la sala.
     * @param seleccion Lista de asientos seleccionados.
     * @param metodoPago Método de pago elegido.
     * @param gestorVentas Gestor central de ventas del sistema.
     * @return El objeto Boleto generado, o null si falló el pago.
     * @throws AsientoOcupadoException Si alguno de los asientos ya estaba vendido.
     */
    public Boleto comprarBoleto(Funcion funcion, String idSala, List<Asiento> seleccion,
                                MetodoDePago metodoPago, GestorVentas gestorVentas)
            throws AsientoOcupadoException {
        return gestorVentas.realizarVenta(this, funcion, idSala, seleccion, metodoPago);
    }
}
