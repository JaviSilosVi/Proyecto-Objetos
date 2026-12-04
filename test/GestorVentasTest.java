import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class GestorVentasTest {

    @Test
    public void testRealizarVentaYCalcularIngresos_CaminoFeliz() throws AsientoOcupadoException {
        GestorVentas ventas = new GestorVentas();
        Cliente cliente = new Cliente("Ana");
        Pelicula peli = new Pelicula("Avatar", "2:40", "B", "Ciencia Ficcion", "Cameron", new ArrayList<>(), "Pandora");
        Funcion funcion = new Funcion("2026-12-20", 19, 0, peli);

        List<Asiento> seleccion = new ArrayList<>();
        seleccion.add(new Asiento("B1", "VIP", 150.0));
        seleccion.add(new Asiento("B2", "VIP", 150.0));

        Boleto b = ventas.realizarVenta(cliente, funcion, "Sala VIP", seleccion, new TarjetaCredito("1234567812345678"));
        assertNotNull(b);
        assertEquals(1, ventas.getBoletosVendidos().size());
        assertEquals(300.0, ventas.calcularIngresosTotales(), 0.01);
    }

    @Test
    public void testRealizarVenta_CaminoTriste_AsientoOcupado() throws AsientoOcupadoException {
        GestorVentas ventas = new GestorVentas();
        Cliente cliente = new Cliente("Ana");
        Pelicula peli = new Pelicula("Avatar", "2:40", "B", "Ciencia Ficcion", "Cameron", new ArrayList<>(), "Pandora");
        Funcion funcion = new Funcion("2026-12-20", 19, 0, peli);

        Asiento ocupado = new Asiento("B1", "VIP", 150.0);
        ocupado.vender();

        List<Asiento> seleccion = new ArrayList<>();
        seleccion.add(ocupado);

        assertThrows(AsientoOcupadoException.class, () -> {
            ventas.realizarVenta(cliente, funcion, "Sala VIP", seleccion, new TarjetaCredito("1234567812345678"));
        });
    }
}
