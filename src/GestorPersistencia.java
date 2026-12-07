import java.util.ArrayList;
import java.util.List;

/**
 * Coordinador de persistencia (DIP / OCP) que opera únicamente contra
 * la interfaz RepositorioArchivo para cargar y guardar archivos de texto.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class GestorPersistencia {
    private List<RepositorioArchivo> repositorios;

    /**
     * Constructor que registra todos los repositorios de archivos del sistema en orden de carga.
     *
     * @param sistema Instancia principal del sistema a persistir.
     */
    public GestorPersistencia(Sistema sistema) {
        this.repositorios = new ArrayList<>();
        // El orden importa: primero administradores y peliculas, luego infraestructura y ventas
        this.repositorios.add(new ArchivoAdministradores(sistema));
        this.repositorios.add(new ArchivoPeliculas(sistema));
        this.repositorios.add(new ArchivoInfraestructura(sistema));
        this.repositorios.add(new ArchivoVentas(sistema));
    }

    /**
     * Carga todos los archivos registrados hacia la memoria del sistema.
     *
     * @throws FormatoArchivoException Si algún archivo tiene formato inválido o corrupto.
     */
    public void cargarTodo() throws FormatoArchivoException {
        for (int i = 0; i < this.repositorios.size(); i++) {
            this.repositorios.get(i).cargar();
        }
    }

    /**
     * Guarda el estado actual de todos los módulos en sus respectivos archivos de texto.
     */
    public void guardarTodo() {
        for (int i = 0; i < this.repositorios.size(); i++) {
            this.repositorios.get(i).guardar();
        }
    }
}
