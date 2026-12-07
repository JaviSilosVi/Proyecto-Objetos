import java.util.HashMap;
import java.util.Map;

/**
 * Representa una función o proyección programada de una película en una fecha y horario.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Funcion {
    private String fecha;
    private int horarioHrs;
    private int horarioMin;
    private Pelicula peliculaProyectada;
    private Sala sala;
    private Map<String, Asiento> asientos;

    /**
     * Constructor de la clase Funcion con validaciones defensivas de fecha y horario.
     *
     * @param fecha Fecha de proyección en formato AAAA-MM-DD.
     * @param horarioHrs Hora de inicio (0 a 23).
     * @param horarioMin Minutos de inicio (0 a 59).
     * @param peliculaProyectada Película que se proyectará.
     * @throws IllegalArgumentException Si algún parámetro tiene formato o rango inválido.
     */
    public Funcion(String fecha, int horarioHrs, int horarioMin, Pelicula peliculaProyectada) {
        if (fecha == null || !fecha.trim().matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("La fecha debe tener el formato AAAA-MM-DD (ej. 2026-12-10).");
        }
        if (horarioHrs < 0 || horarioHrs > 23) {
            throw new IllegalArgumentException("La hora debe estar entre 0 y 23 (ingresaste: " + horarioHrs + ").");
        }
        if (horarioMin < 0 || horarioMin > 59) {
            throw new IllegalArgumentException("Los minutos deben estar entre 0 y 59 (ingresaste: " + horarioMin + ").");
        }
        if (peliculaProyectada == null) {
            throw new IllegalArgumentException("La función debe tener una película asignada.");
        }
        this.fecha = fecha.trim();
        this.horarioHrs = horarioHrs;
        this.horarioMin = horarioMin;
        this.peliculaProyectada = peliculaProyectada;
        this.asientos = new HashMap<>();
    }

    /** @return Fecha de la función. */
    public String getFecha() {
        return fecha;
    }

    /** @param fecha Nueva fecha. */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /** @return Hora de inicio. */
    public int getHorarioHrs() {
        return horarioHrs;
    }

    /** @param horarioHrs Nueva hora de inicio. */
    public void setHorarioHrs(int horarioHrs) {
        this.horarioHrs = horarioHrs;
    }

    /** @return Minutos de inicio. */
    public int getHorarioMin() {
        return horarioMin;
    }

    /** @param horarioMin Nuevos minutos de inicio. */
    public void setHorarioMin(int horarioMin) {
        this.horarioMin = horarioMin;
    }

    /** @return Película proyectada. */
    public Pelicula getPeliculaProyectada() {
        return peliculaProyectada;
    }

    /** @param peliculaProyectada Nueva película proyectada. */
    public void setPeliculaProyectada(Pelicula peliculaProyectada) {
        this.peliculaProyectada = peliculaProyectada;
    }

    /** @return Sala asignada a la función. */
    public Sala getSala() {
        return sala;
    }

    /** @param sala Nueva sala asignada. */
    public void setSala(Sala sala) {
        this.sala = sala;
    }

    /** @return Mapa de asientos propios de esta función. */
    public Map<String, Asiento> getAsientos() {
        return asientos;
    }

    /** @param asientos Nuevo mapa de asientos. */
    public void setAsientos(Map<String, Asiento> asientos) {
        this.asientos = asientos;
    }

    /**
     * Asigna una película a la función.
     *
     * @param peliculaProyectada Película a proyectar.
     */
    public void asignarPeliculas(Pelicula peliculaProyectada) {
        this.peliculaProyectada = peliculaProyectada;
    }

    /**
     * Copia los asientos base de la sala para que esta función tenga su propio estado de ventas.
     *
     * @param plantillaAsientos Mapa de asientos plantilla de la sala.
     */
    public void inicializarAsientos(Map<String, Asiento> plantillaAsientos) {
        this.asientos.clear();
        if (plantillaAsientos != null) {
            for (Asiento plantilla : plantillaAsientos.values()) {
                Asiento nuevo = new Asiento(plantilla.getIdentificador(), plantilla.getTipoAsiento(), plantilla.getPrecio());
                this.asientos.put(nuevo.getIdentificador(), nuevo);
            }
        }
    }

    /**
     * Obtiene un asiento específico de esta función por su identificador.
     *
     * @param idAsiento Código del asiento (ej. A1).
     * @return Objeto Asiento si existe, o null en caso contrario.
     */
    public Asiento obtenerAsiento(String idAsiento) {
        if (this.asientos != null) {
            return this.asientos.get(idAsiento);
        }
        return null;
    }
}
