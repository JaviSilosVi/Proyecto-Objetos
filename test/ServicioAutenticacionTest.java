import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ServicioAutenticacionTest {

    @Test
    public void testRegistrarYAutenticar_CaminoFeliz() {
        ServicioAutenticacion auth = new ServicioAutenticacion();
        auth.registrarAdministrador(new Administrador("Pablo", "1234"));

        Administrador encontrado = auth.autenticarAdmin("pablo", "1234");
        assertNotNull(encontrado);
        assertEquals("Pablo", encontrado.getNombre());
    }

    @Test
    public void testAutenticar_CaminoTriste_PinIncorrectoONulo() {
        ServicioAutenticacion auth = new ServicioAutenticacion();
        auth.registrarAdministrador(new Administrador("Pablo", "1234"));

        assertNull(auth.autenticarAdmin("Pablo", "9999"));
        assertNull(auth.autenticarAdmin(null, "1234"));
    }
}
