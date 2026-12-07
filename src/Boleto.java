import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Representa el comprobante de compra de boletos de cine para un cliente.
 *
 * @author Alejandro Mora Tapia, Chino Campos Yeshua Ismael y Salazar Riou Pablo de Jesus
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

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente != null && !nombreCliente.trim().isEmpty()) {
            this.nombreCliente = nombreCliente.trim();
        }
    }

    public Pelicula getInformacionPelicula() {
        return informacionPelicula;
    }

    public void setInformacionPelicula(Pelicula informacionPelicula) {
        this.informacionPelicula = informacionPelicula;
    }

    public String getInformacionSala() {
        return informacionSala;
    }

    public void setInformacionSala(String informacionSala) {
        this.informacionSala = informacionSala;
    }

    public Funcion getInformacionFuncion() {
        return informacionFuncion;
    }

    public void setInformacionFuncion(Funcion informacionFuncion) {
        this.informacionFuncion = informacionFuncion;
    }

    public List<Asiento> getAsientosAsignados() {
        return asientosAsignados;
    }

    public void setAsientosAsignados(List<Asiento> asientosAsignados) {
        this.asientosAsignados = asientosAsignados;
    }

    public double getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(double totalPagado) {
        this.totalPagado = totalPagado;
    }

    public MetodoDePago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoDePago metodoPago) {
        this.metodoPago = metodoPago;
    }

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

    public void imprimirBoleto() {
        System.out.println(FormateadorBoleto.generarTextoBoleto(this));
    }
}
