import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;

public class ArchivoAdministradoresTest {

    @Test
    public void testGuardarYCargarAdministradores_CaminoFeliz() throws Exception {
        File archivo = new File("administradores.txt");
        byte[] respaldo = archivo.exists() ? Files.readAllBytes(archivo.toPath()) : null;

        try {
            Sistema s1 = new Sistema();
            s1.registrarAdministrador(new Administrador("TestAdmin", "4321"));
            ArchivoAdministradores repo1 = new ArchivoAdministradores(s1);
            repo1.guardar();

            Sistema s2 = new Sistema();
            ArchivoAdministradores repo2 = new ArchivoAdministradores(s2);
            repo2.cargar();

            assertNotNull(s2.autenticarAdmin("TestAdmin", "4321"));
        } finally {
            if (respaldo != null) {
                Files.write(archivo.toPath(), respaldo);
            } else if (archivo.exists()) {
                archivo.delete();
            }
        }
    }

    @Test
    public void testCargarAdministradores_CaminoTriste_ArchivoCorrupto() throws Exception {
        File archivo = new File("administradores.txt");
        byte[] respaldo = archivo.exists() ? Files.readAllBytes(archivo.toPath()) : null;

        try {
            PrintWriter pw = new PrintWriter(new FileWriter(archivo));
            pw.println("LineaSinComaNiPin");
            pw.close();

            Sistema s = new Sistema();
            ArchivoAdministradores repo = new ArchivoAdministradores(s);
            assertThrows(FormatoArchivoException.class, () -> {
                repo.cargar();
            });
        } finally {
            if (respaldo != null) {
                Files.write(archivo.toPath(), respaldo);
            } else if (archivo.exists()) {
                archivo.delete();
            }
        }
    }
}
