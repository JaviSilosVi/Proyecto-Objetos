import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class CatalogoPeliculasTest {

    @Test
    public void testAgregarBuscarYModificar_CaminoFeliz() throws EntidadNoEncontradaException {
        CatalogoPeliculas catalogo = new CatalogoPeliculas();
        List<String> actores = new ArrayList<>();
        actores.add("Jack Black");

        Pelicula p1 = new Pelicula("Kung Fu Panda", "1:32", "A", "Animacion", "Mark", actores, "Panda");
        catalogo.agregarPelicula(p1);

        assertEquals("Kung Fu Panda", catalogo.obtenerPelicula("kung fu").getTitulo());
        assertEquals(1, catalogo.buscarPeliculasPorActor("Jack").size());
        assertEquals(1, catalogo.buscarPeliculasPorClasificacion("A").size());

        Pelicula pMod = new Pelicula("Kung Fu Panda 2", "1:35", "A", "Animacion", "Jennifer", actores, "Secuela");
        assertTrue(catalogo.modificarPelicula("Kung Fu Panda", pMod));
        assertEquals("Kung Fu Panda 2", catalogo.obtenerPelicula("Kung Fu Panda 2").getTitulo());
    }

    @Test
    public void testEliminarPelicula_CaminoTriste() {
        CatalogoPeliculas catalogo = new CatalogoPeliculas();
        assertThrows(EntidadNoEncontradaException.class, () -> {
            catalogo.eliminarPelicula("NoExiste");
        });
    }
}
