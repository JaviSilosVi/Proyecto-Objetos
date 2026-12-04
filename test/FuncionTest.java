import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FuncionTest {

    @Test
    public void testInicializarYObtenerAsiento_CaminoFeliz() {
        Pelicula peli = new Pelicula("Matrix", "2:16", "B", "Accion", "Wachowski", new ArrayList<>(), "Simulacion");
        Funcion funcion = new Funcion("2026-12-15", 19, 30, peli);

        Map<String, Asiento> plantilla = new HashMap<>();
        plantilla.put("A1", new Asiento("A1", "TRADICIONAL", 85.0));
        plantilla.put("A2", new Asiento("A2", "TRADICIONAL", 85.0));

        funcion.inicializarAsientos(plantilla);

        assertNotNull(funcion.obtenerAsiento("A1"));
        assertEquals("DISPONIBLE", funcion.obtenerAsiento("A1").getEstadoAsiento());
        assertEquals("Matrix", funcion.getPeliculaProyectada().getTitulo());
    }

    @Test
    public void testObtenerAsiento_CaminoTriste_NoExiste() {
        Pelicula peli = new Pelicula("Matrix", "2:16", "B", "Accion", "Wachowski", new ArrayList<>(), "Simulacion");
        Funcion funcion = new Funcion("2026-12-15", 19, 30, peli);

        assertNull(funcion.obtenerAsiento("Z99"));
    }
}
