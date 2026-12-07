/**
 * Representa a un administrador del sistema de cines con credenciales de PIN.
 * Permite validar acceso y gestionar películas, cines, salas y funciones.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Administrador extends Usuario {
    private String pinAcceso;

    /**
     * Constructor de la clase Administrador.
     *
     * @param nombre Nombre del administrador.
     * @param pinAcceso PIN secreto de acceso (4 dígitos).
     */
    public Administrador(String nombre, String pinAcceso) {
        super(nombre);
        this.pinAcceso = pinAcceso;
    }

    /** @return PIN secreto del administrador. */
    public String getPinAcceso() {
        return pinAcceso;
    }

    /** @param pinAcceso Nuevo PIN secreto. */
    public void setPinAcceso(String pinAcceso) {
        this.pinAcceso = pinAcceso;
    }

    /**
     * Valida que un PIN tenga exactamente 4 dígitos numéricos.
     *
     * @param pin Cadena con el PIN a validar.
     * @throws IllegalArgumentException Si el PIN es nulo o no tiene exactamente 4 dígitos.
     */
    public static void validarFormatoPin(String pin) {
        if (pin == null || !pin.trim().matches("\\d{4}")) {
            throw new IllegalArgumentException("El PIN debe tener exactamente 4 dígitos numéricos (ej. 1234).");
        }
    }

    /**
     * Verifica si el PIN ingresado coincide con el del administrador.
     *
     * @param pinIngresado PIN capturado por el usuario.
     * @return true si coincide, false si es incorrecto.
     * @throws IllegalArgumentException Si el PIN ingresado es nulo o vacío.
     */
    public boolean validarPin(String pinIngresado) {
        if (pinIngresado == null || pinIngresado.trim().isEmpty()) {
            throw new IllegalArgumentException("El PIN ingresado no puede ser nulo ni vacío.");
        }
        return this.pinAcceso != null && this.pinAcceso.equals(pinIngresado.trim());
    }

    /**
     * Registra una nueva película en el catálogo del sistema.
     *
     * @param nuevaPelicula Objeto Pelicula a registrar.
     * @param sistemaActivo Instancia del sistema donde se guardará.
     */
    public void registraPelicula(Pelicula nuevaPelicula, Sistema sistemaActivo) {
        if (sistemaActivo != null) {
            sistemaActivo.agregarPelicula(nuevaPelicula);
        }
    }

    /**
     * Modifica los datos de una película existente en el sistema.
     *
     * @param tituloActual Título actual de la película.
     * @param modificacion Nueva información de la película.
     * @param sistemaActivo Instancia del sistema.
     * @return true si la modificación fue exitosa.
     * @throws EntidadNoEncontradaException Si la película no existe en el catálogo.
     */
    public boolean modificaPelicula(String tituloActual, Pelicula modificacion, Sistema sistemaActivo) throws EntidadNoEncontradaException {
        if (sistemaActivo != null) {
            return sistemaActivo.modificarPelicula(tituloActual, modificacion);
        } else {
            return false;
        }
    }

    /**
     * Elimina una película del catálogo del sistema.
     *
     * @param tituloElimina Título de la película a eliminar.
     * @param sistemaActivo Instancia del sistema.
     * @return true si fue eliminada correctamente.
     * @throws EntidadNoEncontradaException Si la película no existe.
     */
    public boolean eliminarPelicula(String tituloElimina, Sistema sistemaActivo) throws EntidadNoEncontradaException {
        if (sistemaActivo != null) {
            return sistemaActivo.eliminarPelicula(tituloElimina);
        } else {
            return false;
        }
    }

    /**
     * Busca una película por título dentro del sistema.
     *
     * @param titulo Título de la película.
     * @param sistemaActivo Instancia del sistema.
     * @return Objeto Pelicula encontrado o null si el sistema es nulo.
     * @throws EntidadNoEncontradaException Si la película no existe.
     */
    public Pelicula obtenerPelicula(String titulo, Sistema sistemaActivo) throws EntidadNoEncontradaException {
        if (sistemaActivo != null) {
            return sistemaActivo.obtenerPelicula(titulo);
        } else {
            return null;
        }
    }

    /**
     * Programa una función en una sala específica de un cine.
     *
     * @param idCine Nombre del cine.
     * @param idSala Identificador de la sala.
     * @param nuevaFuncion Función a programar.
     * @param sistemaActivo Instancia del sistema.
     * @return true si se programó con éxito.
     * @throws EntidadNoEncontradaException Si el cine o la sala no existen.
     * @throws ConflictoHorarioException Si existe empalme de horario.
     */
    public boolean programarFuncion(String idCine, String idSala, Funcion nuevaFuncion, Sistema sistemaActivo)
            throws EntidadNoEncontradaException, ConflictoHorarioException {
        if (sistemaActivo != null) {
            return sistemaActivo.programarFuncion(idCine, idSala, nuevaFuncion);
        } else {
            return false;
        }
    }

    /**
     * Cancela una función programada en una sala.
     *
     * @param idCine Nombre del cine.
     * @param idSala Identificador de la sala.
     * @param funcionACancelar Función a cancelar.
     * @param sistemaActivo Instancia del sistema.
     * @return true si se canceló con éxito.
     * @throws EntidadNoEncontradaException Si el cine o la sala no existen.
     */
    public boolean eliminarFuncion(String idCine, String idSala, Funcion funcionACancelar, Sistema sistemaActivo)
            throws EntidadNoEncontradaException {
        if (sistemaActivo != null) {
            return sistemaActivo.cancelarFuncion(idCine, idSala, funcionACancelar);
        } else {
            return false;
        }
    }

    /**
     * Modifica una función programada por otra con nuevos datos.
     *
     * @param idCine Nombre del cine.
     * @param idSala Identificador de la sala.
     * @param funcionActual Función actual.
     * @param funcionModificada Nueva función.
     * @param sistemaActivo Instancia del sistema.
     * @return true si se modificó con éxito.
     * @throws EntidadNoEncontradaException Si el cine o la sala no existen.
     * @throws ConflictoHorarioException Si el nuevo horario choca con otra función.
     */
    public boolean modificarFuncion(String idCine, String idSala, Funcion funcionActual, Funcion funcionModificada, Sistema sistemaActivo)
            throws EntidadNoEncontradaException, ConflictoHorarioException {
        if (sistemaActivo != null) {
            return sistemaActivo.modificarFuncion(idCine, idSala, funcionActual.getFecha(), funcionActual.getHorarioHrs(), funcionModificada);
        } else {
            return false;
        }
    }
}
