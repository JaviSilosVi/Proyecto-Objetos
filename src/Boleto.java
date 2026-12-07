import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Representa el comprobante de compra de boletos de cine para un cliente.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Boleto {
    private Pelicula informacionPelicula;
    private String informacionSala;
    private Funcion informacionFuncion;
    private List<Asiento> asientosAsignados;
    private double totalPagado;
    private MetodoDePago metodoPago;
    private String nombreCliente;

    /**
     * Constructor de la clase Boleto. Calcula automáticamente el total a pagar.
     *
     * @param informacionPelicula Película proyectada.
     * @param informacionSala Identificador de la sala.
     * @param informacionFuncion Función seleccionada.
     * @param asientosAsignados Lista de asientos adquiridos.
     * @param metodoPago Método de pago utilizado.
     */
    public Boleto(Pelicula informacionPelicula, String informacionSala, Funcion informacionFuncion, List<Asiento> asientosAsignados, MetodoDePago metodoPago) {
        this.informacionPelicula = informacionPelicula;
        this.informacionSala = informacionSala;
        this.informacionFuncion = informacionFuncion;
        if (asientosAsignados != null) {
            this.asientosAsignados = asientosAsignados;
        } else {
            this.asientosAsignados = new ArrayList<>();
        }
        this.metodoPago = metodoPago;
        this.nombreCliente = "Invitado";
        this.totalPagado = this.calcularTotal();
    }

    /** @return Nombre del cliente propietario del boleto. */
    public String getNombreCliente() {
        return nombreCliente;
    }

    /** @param nombreCliente Nombre del cliente propietario. */
    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente != null && !nombreCliente.trim().isEmpty()) {
            this.nombreCliente = nombreCliente.trim();
        }
    }

    /** @return Película asociada al boleto. */
    public Pelicula getInformacionPelicula() {
        return informacionPelicula;
    }

    /** @param informacionPelicula Nueva película asociada. */
    public void setInformacionPelicula(Pelicula informacionPelicula) {
        this.informacionPelicula = informacionPelicula;
    }

    /** @return Identificador de la sala. */
    public String getInformacionSala() {
        return informacionSala;
    }

    /** @param informacionSala Nuevo identificador de sala. */
    public void setInformacionSala(String informacionSala) {
        this.informacionSala = informacionSala;
    }

    /** @return Información de la función. */
    public Funcion getInformacionFuncion() {
        return informacionFuncion;
    }

    /** @param informacionFuncion Nueva información de función. */
    public void setInformacionFuncion(Funcion informacionFuncion) {
        this.informacionFuncion = informacionFuncion;
    }

    /** @return Lista de asientos asignados en este boleto. */
    public List<Asiento> getAsientosAsignados() {
        return asientosAsignados;
    }

    /** @param asientosAsignados Nueva lista de asientos asignados. */
    public void setAsientosAsignados(List<Asiento> asientosAsignados) {
        this.asientosAsignados = asientosAsignados;
    }

    /** @return Total pagado por el boleto. */
    public double getTotalPagado() {
        return totalPagado;
    }

    /** @param totalPagado Nuevo total pagado. */
    public void setTotalPagado(double totalPagado) {
        this.totalPagado = totalPagado;
    }

    /** @return Método de pago empleado. */
    public MetodoDePago getMetodoPago() {
        return metodoPago;
    }

    /** @param metodoPago Nuevo método de pago. */
    public void setMetodoPago(MetodoDePago metodoPago) {
        this.metodoPago = metodoPago;
    }

    /**
     * Calcula el monto total sumando el precio de cada asiento asignado.
     *
     * @return Suma total a pagar.
     * @throws IllegalStateException Si no hay asientos asignados o alguno tiene precio negativo.
     */
    public double calcularTotal() {
        if (this.asientosAsignados == null || this.asientosAsignados.isEmpty()) {
            throw new IllegalStateException("Error de estado: El boleto no contiene asientos asignados para calcular el total.");
        }
        double suma = 0.0;
        Iterator<Asiento> iterador = this.asientosAsignados.iterator();
        while (iterador.hasNext()) {
            Asiento a = iterador.next();
            if (a.getPrecio() < 0) {
                throw new IllegalStateException("Error de estado: Precio inválido para el asiento " + a.getIdentificador());
            }
            suma = suma + a.getPrecio();
        }
        return suma;
    }

    /**
     * Imprime en consola el comprobante formateado delegando a FormateadorBoleto.
     */
    public void imprimirBoleto() {
        System.out.println(FormateadorBoleto.generarTextoBoleto(this));
    }
}
