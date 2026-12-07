import java.util.HashMap;
import java.util.Map;

/**
 * Representa una sucursal de cine que administra sus salas y programación de funciones.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Cine {
    private String nombreCine;
    private Map<String, Sala> salas;

    /**
     * Constructor de la clase Cine.
     *
     * @param nombreCine Nombre de la sucursal de cine.
     */
    public Cine(String nombreCine) {
        this.nombreCine = nombreCine;
        this.salas = new HashMap<>();
    }

    /** @return Nombre del cine. */
    public String getNombreCine() {
        return nombreCine;
    }

    /** @param nombreCine Nuevo nombre del cine. */
    public void setNombreCine(String nombreCine) {
        this.nombreCine = nombreCine;
    }

    /** @return Mapa de salas registradas en el cine. */
    public Map<String, Sala> getSalas() {
        return salas;
    }

    /** @param salas Nuevo mapa de salas. */
    public void setSalas(Map<String, Sala> salas) {
        this.salas = salas;
    }

    /**
     * Agrega una nueva sala al cine.
     *
     * @param idSala Identificador de la sala.
     * @param nuevaSala Objeto Sala a registrar.
     */
    public void agregaSala(String idSala, Sala nuevaSala) {
        if (nuevaSala != null) {
            nuevaSala.setIdSala(idSala);
            this.salas.put(idSala, nuevaSala);
        }
    }

    /**
     * Busca una sala por su identificador.
     *
     * @param idSala Identificador de la sala.
     * @return El objeto Sala encontrado.
     * @throws EntidadNoEncontradaException Si la sala no existe en este cine.
     */
    public Sala obtenerSala(String idSala) throws EntidadNoEncontradaException {
        if (this.salas == null || !this.salas.containsKey(idSala)) {
            throw new EntidadNoEncontradaException("La sala '" + idSala + "' no existe en el cine " + this.nombreCine);
        }
        return this.salas.get(idSala);
    }

    /**
     * Elimina una sala del cine.
     *
     * @param idSala Identificador de la sala a eliminar.
     * @return true si fue eliminada correctamente.
     * @throws EntidadNoEncontradaException Si la sala no existe en este cine.
     */
    public boolean eliminaSala(String idSala) throws EntidadNoEncontradaException {
        if (this.salas == null || !this.salas.containsKey(idSala)) {
            throw new EntidadNoEncontradaException("No se puede eliminar: La sala '" + idSala + "' no existe en el cine " + this.nombreCine);
        }
        this.salas.remove(idSala);
        return true;
    }

    /**
     * Modifica o renombra una sala existente en el cine.
     *
     * @param idActual Identificador actual de la sala.
     * @param nuevoId Nuevo identificador para la sala.
     * @param salaActualizada Objeto Sala con la información actualizada.
     * @return true si se modificó correctamente.
     * @throws EntidadNoEncontradaException Si la sala original no existe.
     */
    public boolean modificaSala(String idActual, String nuevoId, Sala salaActualizada) throws EntidadNoEncontradaException {
        if (this.eliminaSala(idActual)) {
            if (salaActualizada != null) {
                salaActualizada.setIdSala(nuevoId);
                this.salas.put(nuevoId, salaActualizada);
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    /**
     * Delega la programación de una función a la sala indicada.
     *
     * @param idSala Identificador de la sala.
     * @param nuevaFuncion Función a programar.
     * @return true si se programó exitosamente.
     * @throws EntidadNoEncontradaException Si la sala no existe.
     * @throws ConflictoHorarioException Si existe empalme de horario.
     */
    public boolean programarFuncion(String idSala, Funcion nuevaFuncion) throws EntidadNoEncontradaException, ConflictoHorarioException {
        Sala sala = this.obtenerSala(idSala);
        return sala.programarFuncion(nuevaFuncion);
    }

    /**
     * Delega la cancelación de una función a la sala indicada.
     *
     * @param idSala Identificador de la sala.
     * @param funcionACancelar Función a cancelar.
     * @return true si fue cancelada.
     * @throws EntidadNoEncontradaException Si la sala no existe.
     */
    public boolean cancelarFuncion(String idSala, Funcion funcionACancelar) throws EntidadNoEncontradaException {
        Sala sala = this.obtenerSala(idSala);
        return sala.cancelarFuncion(funcionACancelar);
    }

    /**
     * Delega la modificación de una función a la sala indicada.
     *
     * @param idSala Identificador de la sala.
     * @param funcionActual Función actual.
     * @param funcionModificada Nueva función.
     * @return true si fue modificada.
     * @throws EntidadNoEncontradaException Si la sala no existe.
     * @throws ConflictoHorarioException Si el nuevo horario choca con otra función.
     */
    public boolean modificarFuncion(String idSala, Funcion funcionActual, Funcion funcionModificada) throws EntidadNoEncontradaException, ConflictoHorarioException {
        Sala sala = this.obtenerSala(idSala);
        return sala.modificarFuncion(funcionActual, funcionModificada);
    }
}
