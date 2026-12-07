import java.util.HashMap;
import java.util.Map;

/**
 * Servicio con Responsabilidad Única (SRP) que gestiona exclusivamente
 * las altas, bajas, modificaciones y consultas de cines.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class GestorCines {
    private Map<String, Cine> cines;

    /**
     * Constructor por defecto. Inicializa el mapa de cines vacío.
     */
    public GestorCines() {
        this.cines = new HashMap<>();
    }

    /**
     * Obtiene el mapa completo de cines registrados.
     *
     * @return Mapa con los nombres de los cines como clave y objetos Cine como valor.
     */
    public Map<String, Cine> getCines() {
        return this.cines;
    }

    /**
     * Reemplaza el mapa de cines registrados.
     *
     * @param cines Nuevo mapa de cines.
     */
    public void setCines(Map<String, Cine> cines) {
        this.cines = cines;
    }

    /**
     * Registra un nuevo cine en el sistema.
     *
     * @param cineNuevo El objeto Cine a agregar.
     */
    public void agregaCine(Cine cineNuevo) {
        if (cineNuevo != null) {
            this.cines.put(cineNuevo.getNombreCine(), cineNuevo);
        }
    }

    /**
     * Busca un cine por coincidencia exacta o parcial de nombre.
     *
     * @param nombreCine Nombre del cine a buscar.
     * @return El objeto Cine encontrado.
     * @throws EntidadNoEncontradaException Si no existe ningún cine con ese nombre.
     */
    public Cine obtenerCine(String nombreCine) throws EntidadNoEncontradaException {
        if (nombreCine == null || nombreCine.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cine no puede estar vacío.");
        }
        if (this.cines == null) {
            throw new EntidadNoEncontradaException("El catálogo de cines está vacío.");
        }
        String busqueda = nombreCine.trim().toLowerCase();

        for (Cine c : this.cines.values()) {
            if (c.getNombreCine().equalsIgnoreCase(busqueda)) {
                return c;
            }
        }
        for (Cine c : this.cines.values()) {
            if (c.getNombreCine().toLowerCase().contains(busqueda)) {
                return c;
            }
        }
        throw new EntidadNoEncontradaException("El cine '" + nombreCine + "' no existe en el sistema.");
    }

    /**
     * Elimina un cine del sistema buscándolo por su nombre.
     *
     * @param nombreCine Nombre del cine a eliminar.
     * @return true si fue eliminado correctamente.
     * @throws EntidadNoEncontradaException Si el cine no existe en el sistema.
     */
    public boolean eliminarCine(String nombreCine) throws EntidadNoEncontradaException {
        Cine cine = obtenerCine(nombreCine);
        this.cines.remove(cine.getNombreCine());
        return true;
    }

    /**
     * Actualiza los datos o el nombre de un cine existente.
     *
     * @param nombreActual Nombre actual del cine a modificar.
     * @param cineActualizado Objeto Cine con la información actualizada.
     * @return true si la modificación fue exitosa.
     * @throws EntidadNoEncontradaException Si el cine original no existe.
     */
    public boolean modificarCine(String nombreActual, Cine cineActualizado) throws EntidadNoEncontradaException {
        Cine cine = obtenerCine(nombreActual);
        if (cineActualizado == null) {
            throw new IllegalArgumentException("El cine actualizado no puede ser nulo.");
        }
        this.cines.remove(cine.getNombreCine());
        this.cines.put(cineActualizado.getNombreCine(), cineActualizado);
        return true;
    }
}
