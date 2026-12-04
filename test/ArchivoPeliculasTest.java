import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.ArrayList;

public class ArchivoPeliculasTest {

    @Test
    public void testGuardarYCargarPeliculas_CaminoFeliz() throws Exception {
        File archivo = new File("peliculas.txt");
        byte[] respaldo = archivo.exists() ? Files.readAllBytes(archivo.toPath()) : null;

        try {
            Sistema s1 = new Sistema();
            s1.agregarPelicula(new Pelicula("Toy Story", "1:21", "A", "Animacion", "Lasseter", new ArrayList<>(), "Juguetes"));
            ArchivoPeliculas repo1 = new ArchivoPeliculas(s1);
            repo1.guardar();

            Sistema s2 = new Sistema();
            ArchivoPeliculas repo2 = new ArchivoPeliculas(s2);
            repo2.cargar();

            Pelicula cargada = s2.obtenerPelicula("Toy Story");
            assertEquals("Toy Story", cargada.getTitulo());
            assertEquals("Animacion", cargada.getGenero());
        } finally {
            if (respaldo != null) {
                Files.write(archivo.toPath(), respaldo);
            } else if (archivo.exists()) {
                archivo.delete();
            }
        }
    }

    @Test
    public void testCargarPeliculas_CaminoTriste_ArchivoCorrupto() throws Exception {
        File archivo = new File("peliculas.txt");
        byte[] respaldo = archivo.exists() ? Files.readAllBytes(archivo.toPath()) : null;

        try {
            PrintWriter pw = new PrintWriter(new FileWriter(archivo));
            pw.println("SoloDos,Campos");
            pw.close();

            Sistema s = new Sistema();
            ArchivoPeliculas repo = new ArchivoPeliculas(s);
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
