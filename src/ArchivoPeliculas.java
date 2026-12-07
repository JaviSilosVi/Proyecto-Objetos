import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Persistencia en archivo de texto para el catálogo de películas (peliculas.txt).
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class ArchivoPeliculas implements RepositorioArchivo {
    private Sistema sistema;
    private String rutaArchivo;

    /**
     * Constructor del repositorio de películas.
     *
     * @param sistema Instancia del sistema.
     */
    public ArchivoPeliculas(Sistema sistema) {
        this.sistema = sistema;
        this.rutaArchivo = "peliculas.txt";
    }

    /**
     * Guarda el catálogo completo de películas en el archivo peliculas.txt.
     */
    @Override
    public void guardar() {
        try {
            FileWriter fw = new FileWriter(this.rutaArchivo);
            PrintWriter pw = new PrintWriter(fw);

            for (Pelicula p : this.sistema.getCatalogoPeliculas().values()) {
                pw.println(p.getTitulo() + "," + p.getDuracion() + "," +
                           p.getClasificacion() + "," + p.getGenero() + "," +
                           p.getDirector() + "," + p.getSinopsis());
            }
            pw.close();
        } catch (Exception e) {
            System.err.println("Error al guardar las peliculas: " + e.getMessage());
        }
    }

    /**
     * Carga las películas desde peliculas.txt hacia el catálogo del sistema.
     *
     * @throws FormatoArchivoException Si alguna línea carece de los campos requeridos.
     */
    @Override
    public void cargar() throws FormatoArchivoException {
        File archivo = new File(this.rutaArchivo);
        if (!archivo.exists()) {
            return;
        }

        try {
            Scanner lector = new Scanner(archivo);
            int numeroLinea = 1;

            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();
                if (!linea.isEmpty()) {
                    String[] datos = linea.split(",");
                    if (datos.length < 6) {
                        lector.close();
                        throw new FormatoArchivoException("El archivo " + this.rutaArchivo + " se encuentra corrupto en la linea " + numeroLinea);
                    }
                    Pelicula peli = new Pelicula(datos[0], datos[1], datos[2], datos[3], datos[4], new ArrayList<>(), datos[5]);
                    this.sistema.agregarPelicula(peli);
                }
                numeroLinea++;
            }
            lector.close();
        } catch (FileNotFoundException e) {
            System.err.println("No se encontro el archivo " + this.rutaArchivo);
        }
    }
}
