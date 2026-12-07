import java.util.ArrayList;
import java.util.List;

/**
 * Coordinador de persistencia (DIP / OCP):
 * Trabaja unicamente contra la interfaz RepositorioArchivo.
 */
public class GestorPersistencia {
    private List<RepositorioArchivo> repositorios;

    public GestorPersistencia(Sistema sistema) {
        this.repositorios = new ArrayList<>();
        // El orden importa: primero administradores y peliculas, luego infraestructura
        this.repositorios.add(new ArchivoAdministradores(sistema));
        this.repositorios.add(new ArchivoPeliculas(sistema));
        this.repositorios.add(new ArchivoInfraestructura(sistema));
        this.repositorios.add(new ArchivoVentas(sistema));
    }

    public void cargarTodo() throws FormatoArchivoException {
        for (int i = 0; i < this.repositorios.size(); i++) {
            this.repositorios.get(i).cargar();
        }
    }

    public void guardarTodo() {
        for (int i = 0; i < this.repositorios.size(); i++) {
            this.repositorios.get(i).guardar();
        }
    }
}
