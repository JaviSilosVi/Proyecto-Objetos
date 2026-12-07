import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

/**
 * Modela una sala física de cine con su matriz de asientos y programación de funciones.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Sala {
    private Map<String, Asiento> asientos;
    private List<Funcion> programacion;
    private String idSala;
    private int filas;
    private int asientosPorFila;
    private String tipoSala;
    private double precioBase;

    /**
     * Constructor básico de la clase Sala.
     *
     * @param idSala Identificador único de la sala (ej. Sala 1).
     */
    public Sala(String idSala) {
        this.idSala = idSala;
        this.filas = 0;
        this.asientosPorFila = 0;
        this.tipoSala = "TRADICIONAL";
        this.precioBase = 0.0;
        this.asientos = new HashMap<>();
        this.programacion = new ArrayList<>();
    }

    /**
     * Constructor con dimensiones y precio base.
     *
     * @param idSala Identificador de la sala.
     * @param filas Número de filas.
     * @param asientosPorFila Número de asientos por fila.
     * @param precioBase Precio base de entrada.
     */
    public Sala(String idSala, int filas, int asientosPorFila, double precioBase) {
        this.idSala = idSala;
        this.filas = filas;
        this.asientosPorFila = asientosPorFila;
        this.tipoSala = "TRADICIONAL";
        this.precioBase = precioBase;
        this.asientos = new HashMap<>();
        this.programacion = new ArrayList<>();
    }

    /** @return Identificador de la sala. */
    public String getIdSala() {
        return idSala;
    }

    /** @param idSala Nuevo identificador de la sala. */
    public void setIdSala(String idSala) {
        this.idSala = idSala;
    }

    /** @return Número de filas de la sala. */
    public int getFilas() {
        return filas;
    }

    /** @param filas Nuevo número de filas. */
    public void setFilas(int filas) {
        this.filas = filas;
    }

    /** @return Cantidad de asientos por fila. */
    public int getAsientosPorFila() {
        return asientosPorFila;
    }

    /** @param asientosPorFila Nueva cantidad de asientos por fila. */
    public void setAsientosPorFila(int asientosPorFila) {
        this.asientosPorFila = asientosPorFila;
    }

    /** @return Tipo de sala (TRADICIONAL, VIP, 3D, IMAX). */
    public String getTipoSala() {
        return tipoSala;
    }

    /** @param tipoSala Nuevo tipo de sala. */
    public void setTipoSala(String tipoSala) {
        this.tipoSala = tipoSala;
    }

    /** @return Precio base del boleto en esta sala. */
    public double getPrecioBase() {
        return precioBase;
    }

    /** @param precioBase Nuevo precio base. */
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    /** @return Mapa de asientos base de la sala. */
    public Map<String, Asiento> getAsientos() {
        return asientos;
    }

    /** @param asientos Nuevo mapa de asientos. */
    public void setAsientos(Map<String, Asiento> asientos) {
        this.asientos = asientos;
    }

    /** @return Lista de funciones programadas en esta sala. */
    public List<Funcion> getProgramacion() {
        return programacion;
    }

    /** @param programacion Nueva lista de funciones. */
    public void setProgramacion(List<Funcion> programacion) {
        this.programacion = programacion;
    }

    /** @return Total de asientos configurados en la sala. */
    public int getTotalAsientos() {
        if (this.asientos != null) {
            return this.asientos.size();
        } else {
            return 0;
        }
    }

    /**
     * Agrega un asiento individual al mapa de asientos de la sala.
     *
     * @param asiento Objeto Asiento a agregar.
     */
    public void agregaAsiento(Asiento asiento) {
        if (asiento != null) {
            this.asientos.put(asiento.getIdentificador(), asiento);
        }
    }

    /**
     * Busca un asiento por su identificador.
     *
     * @param idAsiento Identificador del asiento (ej. A1).
     * @return El objeto Asiento si existe, o null en caso contrario.
     */
    public Asiento obtenerAsiento(String idAsiento) {
        if (this.asientos != null) {
            return this.asientos.get(idAsiento);
        }
        return null;
    }

    /**
     * Genera la matriz de asientos de la sala validando rangos y precio positivo.
     *
     * @param filas Número de filas (1 a 26).
     * @param asientoPorFila Asientos por fila (1 a 30).
     * @param tipo Tipo de sala.
     * @param precio Precio base del boleto (mayor a 0).
     * @throws IllegalArgumentException Si algún parámetro está fuera de rango.
     */
    public void generarAsientos(int filas, int asientoPorFila, String tipo, double precio) {
        if (filas <= 0 || filas > 26) {
            throw new IllegalArgumentException("El número de filas debe estar entre 1 y 26.");
        }
        if (asientoPorFila <= 0 || asientoPorFila > 30) {
            throw new IllegalArgumentException("Los asientos por fila deben estar entre 1 y 30.");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio base del boleto debe ser mayor a $0.");
        }
        this.filas = filas;
        this.asientosPorFila = asientoPorFila;
        this.tipoSala = tipo;
        this.precioBase = precio;
        this.asientos.clear();

        for (int i = 0; i < filas; i++) {
            char letraFila = (char) ('A' + i);
            for (int j = 1; j <= asientoPorFila; j++) {
                String idAsiento = letraFila + String.valueOf(j);
                Asiento nuevoAsiento = new Asiento(idAsiento, tipo, precio);
                this.asientos.put(idAsiento, nuevoAsiento);
            }
        }
    }

    /**
     * Agrega una nueva función verificando que no haya empalme de fecha y hora.
     *
     * @param nuevaFuncion Función a programar.
     * @return true si fue programada con éxito.
     * @throws ConflictoHorarioException Si ya existe una función en esa fecha y hora.
     */
    public boolean agregarFuncion(Funcion nuevaFuncion) throws ConflictoHorarioException {
        if (nuevaFuncion == null) {
            throw new IllegalArgumentException("La función a agregar no puede ser nula.");
        }

        Iterator<Funcion> iterador = this.programacion.iterator();
        while (iterador.hasNext()) {
            Funcion funcionActual = iterador.next();
            if (funcionActual.getFecha() != null && funcionActual.getFecha().equals(nuevaFuncion.getFecha())) {
                if (funcionActual.getHorarioHrs() == nuevaFuncion.getHorarioHrs()) {
                    throw new ConflictoHorarioException("Conflicto de horario: La sala " + this.idSala +
                        " ya tiene una función programada a las " + funcionActual.getHorarioHrs() + ":00 hrs.");
                }
            }
        }

        nuevaFuncion.setSala(this);
        nuevaFuncion.inicializarAsientos(this.asientos);
        this.programacion.add(nuevaFuncion);
        return true;
    }

    /**
     * Alias de agregarFuncion para programar una función en la sala.
     *
     * @param nuevaFuncion Función a programar.
     * @return true si fue programada con éxito.
     * @throws ConflictoHorarioException Si existe conflicto de horario.
     */
    public boolean programarFuncion(Funcion nuevaFuncion) throws ConflictoHorarioException {
        return this.agregarFuncion(nuevaFuncion);
    }

    /**
     * Cancela una función programada buscando por fecha y hora.
     *
     * @param fecha Fecha de la función.
     * @param horarioHrs Hora de la función.
     * @return true si fue cancelada, false si no se encontró.
     */
    public boolean cancelarFuncion(String fecha, int horarioHrs) {
        Iterator<Funcion> iterador = this.programacion.iterator();
        while (iterador.hasNext()) {
            Funcion funcionActual = iterador.next();
            if (funcionActual.getFecha() != null && funcionActual.getFecha().equals(fecha)) {
                if (funcionActual.getHorarioHrs() == horarioHrs) {
                    iterador.remove();
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Cancela una función específica.
     *
     * @param funcionACancelar Objeto Funcion a cancelar.
     * @return true si fue cancelada.
     */
    public boolean cancelarFuncion(Funcion funcionACancelar) {
        if (funcionACancelar != null) {
            return this.cancelarFuncion(funcionACancelar.getFecha(), funcionACancelar.getHorarioHrs());
        } else {
            return false;
        }
    }

    /**
     * Modifica una función existente reemplazándola por una nueva.
     *
     * @param funcionActual Función actual a reemplazar.
     * @param funcionModificada Nueva función.
     * @return true si se modificó con éxito.
     * @throws ConflictoHorarioException Si la nueva función empalma con otra.
     */
    public boolean modificarFuncion(Funcion funcionActual, Funcion funcionModificada) throws ConflictoHorarioException {
        if (this.cancelarFuncion(funcionActual)) {
            return this.agregarFuncion(funcionModificada);
        } else {
            return false;
        }
    }

    /**
     * Imprime en consola el estado actual de los asientos de la sala.
     */
    public void mostrarAsientos() {
        System.out.println("=== Asientos de la sala " + this.idSala + " ===");
        if (this.asientos != null) {
            for (Asiento a : this.asientos.values()) {
                System.out.print("[" + a.getIdentificador() + " - " + a.getEstadoAsiento() + "] ");
            }
        }
        System.out.println();
    }
}
