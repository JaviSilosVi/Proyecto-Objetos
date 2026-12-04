import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class PeliculaTest {

    @Test
    public void testCrearPeliculaYGetters_CaminoFeliz() {
        List<String> actores = new ArrayList<>();
        actores.add("Keanu Reeves");
        Pelicula peli = new Pelicula("John Wick", "1:41", "C", "Accion", "Chad Stahelski", actores, "Venganza");

        assertEquals("John Wick", peli.getTitulo());
        assertEquals("1:41", peli.getDuracion());
        assertEquals("C", peli.getClasificacion());
        assertEquals("Accion", peli.getGenero());
        assertEquals("Chad Stahelski", peli.getDirector());
        assertTrue(peli.getActores().contains("Keanu Reeves"));
    }
}
