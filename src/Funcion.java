import java.util.HashMap;
import java.util.Map;

/**
 * Representa una funcion o proyeccion programada de una pelicula en una fecha y horario.
 *
 * @author Alejandro Mora Tapia, Chino Campos Yeshua Ismael y Salazar Riou Pablo de Jesus
 * @version 2.0
 */
public class Funcion {
    private String fecha;
    private int horarioHrs;
    private int horarioMin;
    private Pelicula peliculaProyectada;
    private Sala sala;
    private Map<String, Asiento> asientos;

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

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getHorarioHrs() {
        return horarioHrs;
    }

    public void setHorarioHrs(int horarioHrs) {
        this.horarioHrs = horarioHrs;
    }

    public int getHorarioMin() {
        return horarioMin;
    }

    public void setHorarioMin(int horarioMin) {
        this.horarioMin = horarioMin;
    }

    public Pelicula getPeliculaProyectada() {
        return peliculaProyectada;
    }

    public void setPeliculaProyectada(Pelicula peliculaProyectada) {
        this.peliculaProyectada = peliculaProyectada;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public Map<String, Asiento> getAsientos() {
        return asientos;
    }

    public void setAsientos(Map<String, Asiento> asientos) {
        this.asientos = asientos;
    }

    public void asignarPeliculas(Pelicula peliculaProyectada) {
        this.peliculaProyectada = peliculaProyectada;
    }

    public void inicializarAsientos(Map<String, Asiento> plantillaAsientos) {
        this.asientos.clear();
        if (plantillaAsientos != null) {
            for (Asiento plantilla : plantillaAsientos.values()) {
                Asiento nuevo = new Asiento(plantilla.getIdentificador(), plantilla.getTipoAsiento(), plantilla.getPrecio());
                this.asientos.put(nuevo.getIdentificador(), nuevo);
            }
        }
    }

    public Asiento obtenerAsiento(String idAsiento) {
        if (this.asientos != null) {
            return this.asientos.get(idAsiento);
        }
        return null;
    }
}
