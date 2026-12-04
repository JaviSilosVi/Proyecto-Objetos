import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class FormateadorBoletoTest {

    @Test
    public void testGenerarTextoBoleto_CaminoFeliz() {
        Pelicula peli = new Pelicula("Shrek", "1:30", "A", "Animacion", "Andrew", new ArrayList<>(), "Ogro");
        Funcion funcion = new Funcion("2026-12-22", 16, 15, peli);
        List<Asiento> asientos = new ArrayList<>();
        asientos.add(new Asiento("C3", "TRADICIONAL", 75.0));

        Boleto boleto = new Boleto(peli, "Sala 2", funcion, asientos, new Paypal("test@mail.com"));
        String texto = FormateadorBoleto.generarTextoBoleto(boleto);

        assertTrue(texto.contains("Shrek"));
        assertTrue(texto.contains("Sala 2"));
        assertTrue(texto.contains("C3"));
        assertTrue(texto.contains("75.0"));
    }

    @Test
    public void testGenerarTextoBoleto_Nulo() {
        assertEquals("", FormateadorBoleto.generarTextoBoleto(null));
    }
}
