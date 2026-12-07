import java.util.ArrayList;
import java.util.List;

/**
 * Servicio con Responsabilidad Única (SRP) encargado de coordinar la venta de boletos,
 * mantener el historial de ventas y calcular los ingresos totales.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class GestorVentas {
    private List<Boleto> boletosVendidos;

    /**
     * Constructor por defecto. Inicializa la lista de boletos vendidos.
     */
    public GestorVentas() {
        this.boletosVendidos = new ArrayList<>();
    }

    /**
     * Realiza la venta atómica de boletos: valida disponibilidad, procesa el cobro,
     * marca los asientos como vendidos y registra el boleto en el historial.
     *
     * @param cliente Cliente que realiza la compra.
     * @param funcion Función seleccionada.
     * @param idSala Identificador de la sala.
     * @param seleccion Lista de asientos seleccionados.
     * @param metodoPago Método de pago elegido.
     * @return El objeto Boleto generado, o null si el pago fue rechazado o los datos son incompletos.
     * @throws AsientoOcupadoException Si alguno de los asientos ya no está disponible.
     */
    public Boleto realizarVenta(Cliente cliente, Funcion funcion, String idSala,
                                List<Asiento> seleccion, MetodoDePago metodoPago)
                                throws AsientoOcupadoException {
        if (funcion == null || seleccion == null || seleccion.isEmpty() || metodoPago == null) {
            System.out.println("Datos de compra incompletos.");
            return null;
        }

        double total = 0.0;
        for (int i = 0; i < seleccion.size(); i++) {
            Asiento a = seleccion.get(i);
            if (!a.getEstadoAsiento().equalsIgnoreCase("DISPONIBLE")) {
                throw new AsientoOcupadoException("El asiento " + a.getIdentificador() + " ya no está disponible.");
            }
            total = total + a.getPrecio();
        }

        boolean pagoAprobado = metodoPago.procesarPago(total);
        if (!pagoAprobado) {
            System.out.println("El pago no pudo ser procesado.");
            return null;
        }

        for (int i = 0; i < seleccion.size(); i++) {
            seleccion.get(i).vender();
        }

        Boleto nuevoBoleto = new Boleto(funcion.getPeliculaProyectada(), idSala, funcion, seleccion, metodoPago);
        nuevoBoleto.setTotalPagado(total);
        if (cliente != null) {
            nuevoBoleto.setNombreCliente(cliente.getNombre());
            System.out.println("Compra exitosa para el cliente " + cliente.getNombre());
        }
        registrarBoleto(nuevoBoleto);
        return nuevoBoleto;
    }

    /**
     * Registra manualmente un boleto en el historial de ventas.
     *
     * @param boleto El comprobante de venta a guardar.
     */
    public void registrarBoleto(Boleto boleto) {
        if (boleto != null) {
            this.boletosVendidos.add(boleto);
        }
    }

    /**
     * Calcula la suma total de ingresos de todos los boletos vendidos.
     *
     * @return Monto total recaudado.
     */
    public double calcularIngresosTotales() {
        double total = 0.0;
        for (int i = 0; i < this.boletosVendidos.size(); i++) {
            total = total + this.boletosVendidos.get(i).getTotalPagado();
        }
        return total;
    }

    /**
     * Obtiene la lista completa de boletos vendidos.
     *
     * @return Lista de objetos Boleto.
     */
    public List<Boleto> getBoletosVendidos() {
        return this.boletosVendidos;
    }

    /**
     * Reemplaza la lista de boletos vendidos.
     *
     * @param boletosVendidos Nueva lista de boletos.
     */
    public void setBoletosVendidos(List<Boleto> boletosVendidos) {
        this.boletosVendidos = boletosVendidos;
    }
}
