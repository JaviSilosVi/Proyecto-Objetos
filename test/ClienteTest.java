import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteTest {

    @Test
    public void testComprarBoleto_CaminoFeliz() throws AsientoOcupadoException {
        Cliente cliente = new Cliente("Pablo");
        Pelicula peli = new Pelicula("Inception", "2:28", "B", "Ciencia Ficcion", "Nolan", new ArrayList<>(), "Suenos");
        Funcion funcion = new Funcion("2026-12-10", 20, 0, peli);

        List<Asiento> seleccion = new ArrayList<>();
        seleccion.add(new Asiento("A1", "TRADICIONAL", 80.0));
        seleccion.add(new Asiento("A2", "TRADICIONAL", 80.0));

        MetodoDePago pago = new Paypal("pablo@correo.com");
        Boleto boleto = cliente.comprarBoleto(funcion, "Sala 1", seleccion, pago);

        assertNotNull(boleto);
        assertEquals(160.0, boleto.getTotalPagado(), 0.01);
        assertEquals("VENDIDO", seleccion.get(0).getEstadoAsiento());
        assertEquals("VENDIDO", seleccion.get(1).getEstadoAsiento());
    }

    @Test
    public void testComprarBoleto_CaminoTriste_AsientoOcupado() throws AsientoOcupadoException {
        Cliente cliente = new Cliente("Pablo");
        Pelicula peli = new Pelicula("Inception", "2:28", "B", "Ciencia Ficcion", "Nolan", new ArrayList<>(), "Suenos");
        Funcion funcion = new Funcion("2026-12-10", 20, 0, peli);

        Asiento asiento = new Asiento("A1", "TRADICIONAL", 80.0);
        asiento.vender(); // Ya vendido

        List<Asiento> seleccion = new ArrayList<>();
        seleccion.add(asiento);

        MetodoDePago pago = new Paypal("pablo@correo.com");
        assertThrows(AsientoOcupadoException.class, () -> {
            cliente.comprarBoleto(funcion, "Sala 1", seleccion, pago);
        });
    }
}
