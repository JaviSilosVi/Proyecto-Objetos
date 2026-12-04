import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.ArrayList;

public class ArchivoInfraestructuraTest {

    @Test
    public void testGuardarYCargarInfraestructura_CaminoFeliz() throws Exception {
        File archivo = new File("infraestructura.txt");
        byte[] respaldo = archivo.exists() ? Files.readAllBytes(archivo.toPath()) : null;

        try {
            Sistema s1 = new Sistema();
            Pelicula p = new Pelicula("Dune", "2:35", "B", "Ciencia Ficcion", "Villeneuve", new ArrayList<>(), "Desierto");
            s1.agregarPelicula(p);

            Cine cine = new Cine("Cine Test");
            Sala sala = new Sala("Sala 1");
            sala.generarAsientos(2, 2, "VIP", 120.0);
            cine.agregaSala("Sala 1", sala);
            s1.agregaCine(cine);

            Funcion f = new Funcion("2026-12-25", 21, 0, p);
            sala.programarFuncion(f);
            f.obtenerAsiento("A1").vender();

            ArchivoInfraestructura repo1 = new ArchivoInfraestructura(s1);
            repo1.guardar();

            Sistema s2 = new Sistema();
            s2.agregarPelicula(p);
            ArchivoInfraestructura repo2 = new ArchivoInfraestructura(s2);
            repo2.cargar();

            Cine cineCargado = s2.obtenerCine("Cine Test");
            Sala salaCargada = cineCargado.obtenerSala("Sala 1");
            assertEquals(1, salaCargada.getProgramacion().size());
            assertEquals("VENDIDO", salaCargada.getProgramacion().get(0).obtenerAsiento("A1").getEstadoAsiento());
        } finally {
            if (respaldo != null) {
                Files.write(archivo.toPath(), respaldo);
            } else if (archivo.exists()) {
                archivo.delete();
            }
        }
    }

    @Test
    public void testCargarInfraestructura_CaminoTriste_ArchivoCorrupto() throws Exception {
        File archivo = new File("infraestructura.txt");
        byte[] respaldo = archivo.exists() ? Files.readAllBytes(archivo.toPath()) : null;

        try {
            PrintWriter pw = new PrintWriter(new FileWriter(archivo));
            pw.println("CINE");
            pw.close();

            Sistema s = new Sistema();
            ArchivoInfraestructura repo = new ArchivoInfraestructura(s);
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
