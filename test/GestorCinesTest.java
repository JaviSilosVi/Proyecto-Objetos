import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestorCinesTest {

    @Test
    public void testAgregarObtenerYModificarCine_CaminoFeliz() throws EntidadNoEncontradaException {
        GestorCines gestor = new GestorCines();
        Cine cine = new Cine("Cinepolis Centro");
        gestor.agregaCine(cine);

        assertEquals("Cinepolis Centro", gestor.obtenerCine("centro").getNombreCine());

        Cine cineActualizado = new Cine("Cinepolis Norte");
        assertTrue(gestor.modificarCine("Cinepolis Centro", cineActualizado));
        assertEquals("Cinepolis Norte", gestor.obtenerCine("Cinepolis Norte").getNombreCine());
    }

    @Test
    public void testEliminarCine_CaminoTriste() {
        GestorCines gestor = new GestorCines();
        assertThrows(EntidadNoEncontradaException.class, () -> {
            gestor.eliminarCine("CineInexistente");
        });
    }
}
