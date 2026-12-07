import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Persistencia en archivo de texto para los administradores (administradores.txt).
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class ArchivoAdministradores implements RepositorioArchivo {
    private Sistema sistema;
    private String rutaArchivo;

    /**
     * Constructor del repositorio de administradores.
     *
     * @param sistema Instancia del sistema.
     */
    public ArchivoAdministradores(Sistema sistema) {
        this.sistema = sistema;
        this.rutaArchivo = "administradores.txt";
    }

    /**
     * Guarda todos los administradores registrados en el archivo administradores.txt.
     */
    @Override
    public void guardar() {
        try {
            FileWriter fw = new FileWriter(this.rutaArchivo);
            PrintWriter pw = new PrintWriter(fw);

            for (Administrador admin : this.sistema.getAdministradores().values()) {
                pw.println(admin.getNombre() + "," + admin.getPinAcceso());
            }
            pw.close();
        } catch (Exception e) {
            System.err.println("Error al guardar administradores: " + e.getMessage());
        }
    }

    /**
     * Carga los administradores desde administradores.txt hacia el sistema.
     *
     * @throws FormatoArchivoException Si alguna línea del archivo está corrupta o incompleta.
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
                    if (datos.length < 2) {
                        lector.close();
                        throw new FormatoArchivoException("El archivo " + this.rutaArchivo + " esta corrupto en la linea " + numeroLinea);
                    }
                    Administrador admin = new Administrador(datos[0].trim(), datos[1].trim());
                    this.sistema.registrarAdministrador(admin);
                }
                numeroLinea++;
            }
            lector.close();
        } catch (FileNotFoundException e) {
            System.err.println("No se encontro el archivo " + this.rutaArchivo);
        }
    }
}
