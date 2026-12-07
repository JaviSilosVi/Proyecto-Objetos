import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio con Responsabilidad Única (SRP) que administra el catálogo de películas
 * y concentra los métodos de filtrado y búsqueda.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class CatalogoPeliculas {
    private Map<String, Pelicula> catalogo;

    /**
     * Constructor por defecto. Inicializa el catálogo vacío.
     */
    public CatalogoPeliculas() {
        this.catalogo = new HashMap<>();
    }

    /**
     * Obtiene el mapa completo del catálogo de películas.
     *
     * @return Mapa de películas indexado por título.
     */
    public Map<String, Pelicula> getCatalogo() {
        return this.catalogo;
    }

    /**
     * Reemplaza el mapa del catálogo de películas.
     *
     * @param catalogo Nuevo mapa de películas.
     */
    public void setCatalogo(Map<String, Pelicula> catalogo) {
        this.catalogo = catalogo;
    }

    /**
     * Agrega una nueva película al catálogo.
     *
     * @param nuevaPelicula Objeto Pelicula a registrar.
     */
    public void agregarPelicula(Pelicula nuevaPelicula) {
        if (nuevaPelicula != null) {
            this.catalogo.put(nuevaPelicula.getTitulo(), nuevaPelicula);
        }
    }

    /**
     * Busca una película por coincidencia exacta o parcial de título.
     *
     * @param titulo Título de la película a buscar.
     * @return El objeto Pelicula encontrado.
     * @throws EntidadNoEncontradaException Si la película no se encuentra en el catálogo.
     */
    public Pelicula obtenerPelicula(String titulo) throws EntidadNoEncontradaException {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título de la película no puede estar vacío.");
        }
        if (this.catalogo == null) {
            throw new EntidadNoEncontradaException("El catálogo de películas está vacío.");
        }
        String busqueda = titulo.trim().toLowerCase();

        for (Pelicula p : this.catalogo.values()) {
            if (p.getTitulo().equalsIgnoreCase(busqueda)) {
                return p;
            }
        }
        for (Pelicula p : this.catalogo.values()) {
            if (p.getTitulo().toLowerCase().contains(busqueda)) {
                return p;
            }
        }
        throw new EntidadNoEncontradaException("La película '" + titulo + "' no fue encontrada en el catálogo.");
    }

    /**
     * Elimina una película del catálogo buscándola por título.
     *
     * @param titulo Título de la película a eliminar.
     * @return true si fue eliminada correctamente.
     * @throws EntidadNoEncontradaException Si la película no existe en el catálogo.
     */
    public boolean eliminarPelicula(String titulo) throws EntidadNoEncontradaException {
        Pelicula p = obtenerPelicula(titulo);
        this.catalogo.remove(p.getTitulo());
        return true;
    }

    /**
     * Modifica los datos de una película existente en el catálogo.
     *
     * @param tituloActual Título actual de la película a modificar.
     * @param modificacion Nuevo objeto Pelicula con los datos actualizados.
     * @return true si la modificación fue exitosa.
     * @throws EntidadNoEncontradaException Si la película original no existe.
     */
    public boolean modificarPelicula(String tituloActual, Pelicula modificacion) throws EntidadNoEncontradaException {
        Pelicula p = obtenerPelicula(tituloActual);
        if (modificacion == null) {
            throw new IllegalArgumentException("La película modificada no puede ser nula.");
        }
        this.catalogo.remove(p.getTitulo());
        this.catalogo.put(modificacion.getTitulo(), modificacion);
        return true;
    }

    /**
     * Filtra las películas del catálogo donde participa un actor específico.
     *
     * @param actorBuscado Nombre o fragmento del nombre del actor.
     * @return Lista de películas coincidentes.
     */
    public List<Pelicula> buscarPeliculasPorActor(String actorBuscado) {
        List<Pelicula> encontradas = new ArrayList<>();
        if (this.catalogo != null) {
            for (Pelicula p : this.catalogo.values()) {
                if (p.getActores() != null) {
                    for (String actor : p.getActores()) {
                        if (actor.toLowerCase().contains(actorBuscado.toLowerCase())) {
                            encontradas.add(p);
                            break;
                        }
                    }
                }
            }
        }
        return encontradas;
    }

    /**
     * Filtra las películas del catálogo por su clasificación de edad.
     *
     * @param clasificacion Clasificación deseada (ej. A, B, B15, C).
     * @return Lista de películas coincidentes.
     */
    public List<Pelicula> buscarPeliculasPorClasificacion(String clasificacion) {
        List<Pelicula> encontradas = new ArrayList<>();
        if (this.catalogo != null) {
            for (Pelicula p : this.catalogo.values()) {
                if (p.getClasificacion().equalsIgnoreCase(clasificacion)) {
                    encontradas.add(p);
                }
            }
        }
        return encontradas;
    }
}
