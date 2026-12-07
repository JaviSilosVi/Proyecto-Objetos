import java.util.ArrayList;
import java.util.List;

/**
 * Representa una película registrada en el catálogo del sistema.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Pelicula {
    private String titulo;
    private String duracion;
    private String clasificacion;
    private String genero;
    private String director;
    private List<String> actores;
    private String sinopsis;

    /**
     * Constructor completo de la clase Pelicula.
     *
     * @param titulo Título de la película.
     * @param duracion Duración en formato H:MM.
     * @param clasificacion Clasificación de edad (A, B, B15, C).
     * @param genero Género cinematográfico.
     * @param director Nombre del director.
     * @param actores Lista de actores principales.
     * @param sinopsis Breve descripción de la trama.
     */
    public Pelicula(String titulo, String duracion, String clasificacion, String genero, String director, List<String> actores, String sinopsis) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.clasificacion = clasificacion;
        this.genero = genero;
        this.director = director;
        if (actores != null) {
            this.actores = actores;
        } else {
            this.actores = new ArrayList<>();
        }
        this.sinopsis = sinopsis;
    }

    /** @return Título de la película. */
    public String getTitulo() {
        return titulo;
    }

    /** @param titulo Nuevo título de la película. */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /** @return Duración de la película. */
    public String getDuracion() {
        return duracion;
    }

    /** @param duracion Nueva duración. */
    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    /** @return Clasificación de la película. */
    public String getClasificacion() {
        return clasificacion;
    }

    /** @param clasificacion Nueva clasificación. */
    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    /** @return Género de la película. */
    public String getGenero() {
        return genero;
    }

    /** @param genero Nuevo género. */
    public void setGenero(String genero) {
        this.genero = genero;
    }

    /** @return Director de la película. */
    public String getDirector() {
        return director;
    }

    /** @param director Nuevo director. */
    public void setDirector(String director) {
        this.director = director;
    }

    /** @return Lista de actores participantes. */
    public List<String> getActores() {
        return actores;
    }

    /** @param actores Nueva lista de actores. */
    public void setActores(List<String> actores) {
        this.actores = actores;
    }

    /** @return Sinopsis de la película. */
    public String getSinopsis() {
        return sinopsis;
    }

    /** @param sinopsis Nueva sinopsis. */
    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }
}
