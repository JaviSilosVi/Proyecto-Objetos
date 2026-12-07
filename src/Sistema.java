import java.util.List;
import java.util.Map;

/**
 * Fachada (Facade) principal del sistema que coordina los submódulos:
 * ServicioAutenticacion, GestorCines, CatalogoPeliculas, GestorVentas y GestorPersistencia.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Sistema {
    private ServicioAutenticacion servicioAuth;
    private GestorCines gestorCines;
    private CatalogoPeliculas catalogoPeliculas;
    private GestorVentas gestorVentas;
    private GestorPersistencia persistencia;

    /**
     * Constructor por defecto. Inicializa todos los submódulos del sistema en memoria.
     */
    public Sistema() {
        this.servicioAuth = new ServicioAutenticacion();
        this.gestorCines = new GestorCines();
        this.catalogoPeliculas = new CatalogoPeliculas();
        this.gestorVentas = new GestorVentas();
        this.persistencia = null;
    }

    /**
     * Activa el módulo de persistencia en archivos de texto (.txt).
     */
    public void activarPersistencia() {
        this.persistencia = new GestorPersistencia(this);
    }

    /**
     * Carga los datos guardados desde los archivos de texto si la persistencia está activa.
     *
     * @throws FormatoArchivoException Si algún archivo presenta un formato corrupto.
     */
    public void cargarDatos() throws FormatoArchivoException {
        if (this.persistencia != null) {
            this.persistencia.cargarTodo();
        }
    }

    /**
     * Guarda todos los cambios actuales en los archivos de texto si la persistencia está activa.
     */
    public void guardarCambios() {
        if (this.persistencia != null) {
            this.persistencia.guardarTodo();
        }
    }

    /**
     * Inicializa el sistema mostrando el mensaje de arranque.
     *
     * @return true si el sistema arrancó correctamente.
     */
    public boolean inicia() {
        System.out.println("Sistema de Gestion de Cines iniciado con exito.");
        return true;
    }

    /** @return Submódulo de autenticación de administradores. */
    public ServicioAutenticacion getServicioAuth() {
        return this.servicioAuth;
    }

    /** @return Submódulo gestor de cines. */
    public GestorCines getGestorCines() {
        return this.gestorCines;
    }

    /** @return Submódulo de catálogo de películas. */
    public CatalogoPeliculas getModuloPeliculas() {
        return this.catalogoPeliculas;
    }

    /** @return Submódulo gestor de ventas y boletos. */
    public GestorVentas getGestorVentas() {
        return this.gestorVentas;
    }

    /** @return Mapa de administradores registrados. */
    public Map<String, Administrador> getAdministradores() {
        return this.servicioAuth.getAdministradores();
    }

    /**
     * Registra un nuevo administrador en el servicio de autenticación.
     *
     * @param admin Administrador a registrar.
     */
    public void registrarAdministrador(Administrador admin) {
        this.servicioAuth.registrarAdministrador(admin);
    }

    /**
     * Autentica un administrador por nombre y PIN.
     *
     * @param nombre Nombre de usuario.
     * @param pin PIN de 4 dígitos.
     * @return Administrador autenticado o null si es inválido.
     */
    public Administrador autenticarAdmin(String nombre, String pin) {
        return this.servicioAuth.autenticarAdmin(nombre, pin);
    }

    /** @return Mapa de cines registrados. */
    public Map<String, Cine> getCines() {
        return this.gestorCines.getCines();
    }

    /**
     * Reemplaza el mapa de cines del sistema.
     *
     * @param cines Nuevo mapa de cines.
     */
    public void setCines(Map<String, Cine> cines) {
        this.gestorCines.setCines(cines);
    }

    /**
     * Agrega un nuevo cine al sistema.
     *
     * @param cineNuevo Objeto Cine a registrar.
     */
    public void agregaCine(Cine cineNuevo) {
        this.gestorCines.agregaCine(cineNuevo);
    }

    /**
     * Busca un cine por su nombre.
     *
     * @param nombreCine Nombre del cine.
     * @return El objeto Cine encontrado.
     * @throws EntidadNoEncontradaException Si el cine no existe.
     */
    public Cine obtenerCine(String nombreCine) throws EntidadNoEncontradaException {
        return this.gestorCines.obtenerCine(nombreCine);
    }

    /**
     * Elimina un cine del sistema.
     *
     * @param nombreCine Nombre del cine a eliminar.
     * @return true si fue eliminado.
     * @throws EntidadNoEncontradaException Si el cine no existe.
     */
    public boolean eliminarCine(String nombreCine) throws EntidadNoEncontradaException {
        return this.gestorCines.eliminarCine(nombreCine);
    }

    /**
     * Modifica los datos de un cine existente.
     *
     * @param nombreActual Nombre actual del cine.
     * @param cineActualizado Objeto Cine actualizado.
     * @return true si se modificó con éxito.
     * @throws EntidadNoEncontradaException Si el cine original no existe.
     */
    public boolean modificarCine(String nombreActual, Cine cineActualizado) throws EntidadNoEncontradaException {
        return this.gestorCines.modificarCine(nombreActual, cineActualizado);
    }

    /** @return Mapa del catálogo de películas. */
    public Map<String, Pelicula> getCatalogoPeliculas() {
        return this.catalogoPeliculas.getCatalogo();
    }

    /**
     * Reemplaza el catálogo de películas.
     *
     * @param catalogoPeliculas Nuevo mapa de películas.
     */
    public void setCatalogoPeliculas(Map<String, Pelicula> catalogoPeliculas) {
        this.catalogoPeliculas.setCatalogo(catalogoPeliculas);
    }

    /**
     * Agrega una película al catálogo.
     *
     * @param nuevaPelicula Objeto Pelicula a registrar.
     */
    public void agregarPelicula(Pelicula nuevaPelicula) {
        this.catalogoPeliculas.agregarPelicula(nuevaPelicula);
    }

    /**
     * Busca una película por título.
     *
     * @param titulo Título de la película.
     * @return Objeto Pelicula encontrado.
     * @throws EntidadNoEncontradaException Si la película no existe.
     */
    public Pelicula obtenerPelicula(String titulo) throws EntidadNoEncontradaException {
        return this.catalogoPeliculas.obtenerPelicula(titulo);
    }

    /**
     * Elimina una película del catálogo.
     *
     * @param titulo Título de la película a eliminar.
     * @return true si fue eliminada.
     * @throws EntidadNoEncontradaException Si la película no existe.
     */
    public boolean eliminarPelicula(String titulo) throws EntidadNoEncontradaException {
        return this.catalogoPeliculas.eliminarPelicula(titulo);
    }

    /**
     * Modifica una película existente en el catálogo.
     *
     * @param tituloActual Título actual.
     * @param modificacion Nueva información de la película.
     * @return true si se modificó correctamente.
     * @throws EntidadNoEncontradaException Si la película original no existe.
     */
    public boolean modificarPelicula(String tituloActual, Pelicula modificacion) throws EntidadNoEncontradaException {
        return this.catalogoPeliculas.modificarPelicula(tituloActual, modificacion);
    }

    /**
     * Busca películas por nombre de actor.
     *
     * @param actorBuscado Nombre del actor.
     * @return Lista de películas coincidentes.
     */
    public List<Pelicula> buscarPeliculasPorActor(String actorBuscado) {
        return this.catalogoPeliculas.buscarPeliculasPorActor(actorBuscado);
    }

    /**
     * Busca películas por clasificación de edad.
     *
     * @param clasificacion Clasificación deseada.
     * @return Lista de películas coincidentes.
     */
    public List<Pelicula> buscarPeliculasPorClasificacion(String clasificacion) {
        return this.catalogoPeliculas.buscarPeliculasPorClasificacion(clasificacion);
    }

    /**
     * Programa una función en una sala específica de un cine.
     *
     * @param idCine Nombre del cine.
     * @param idSala Identificador de la sala.
     * @param nuevaFuncion Función a programar.
     * @return true si se programó correctamente.
     * @throws EntidadNoEncontradaException Si el cine o la sala no existen.
     * @throws ConflictoHorarioException Si existe empalme de horario.
     */
    public boolean programarFuncion(String idCine, String idSala, Funcion nuevaFuncion)
            throws EntidadNoEncontradaException, ConflictoHorarioException {
        Cine cine = this.obtenerCine(idCine);
        return cine.programarFuncion(idSala, nuevaFuncion);
    }

    /**
     * Elimina una función por fecha y hora.
     *
     * @param nombreCine Nombre del cine.
     * @param idSala Identificador de la sala.
     * @param fecha Fecha de la función.
     * @param horarioHrs Hora de la función.
     * @return true si fue cancelada.
     * @throws EntidadNoEncontradaException Si el cine o la sala no existen.
     */
    public boolean eliminarFuncion(String nombreCine, String idSala, String fecha, int horarioHrs)
            throws EntidadNoEncontradaException {
        Cine cine = this.obtenerCine(nombreCine);
        Sala sala = cine.obtenerSala(idSala);
        return sala.cancelarFuncion(fecha, horarioHrs);
    }

    /**
     * Modifica una función programada reemplazándola por una nueva.
     *
     * @param nombreCine Nombre del cine.
     * @param idSala Identificador de la sala.
     * @param fecha Fecha actual.
     * @param horarioHrs Hora actual.
     * @param nuevaFuncion Nueva función.
     * @return true si fue modificada.
     * @throws EntidadNoEncontradaException Si el cine o la sala no existen.
     * @throws ConflictoHorarioException Si la nueva función empalma con otra.
     */
    public boolean modificarFuncion(String nombreCine, String idSala, String fecha, int horarioHrs, Funcion nuevaFuncion)
            throws EntidadNoEncontradaException, ConflictoHorarioException {
        Cine cine = this.obtenerCine(nombreCine);
        Sala sala = cine.obtenerSala(idSala);
        if (sala.cancelarFuncion(fecha, horarioHrs)) {
            return sala.programarFuncion(nuevaFuncion);
        }
        return false;
    }

    /**
     * Cancela una función específica.
     *
     * @param idCine Nombre del cine.
     * @param idSala Identificador de la sala.
     * @param funcionACancelar Objeto Funcion a cancelar.
     * @return true si se canceló.
     * @throws EntidadNoEncontradaException Si el cine o la sala no existen.
     */
    public boolean cancelarFuncion(String idCine, String idSala, Funcion funcionACancelar)
            throws EntidadNoEncontradaException {
        Cine cine = this.obtenerCine(idCine);
        return cine.cancelarFuncion(idSala, funcionACancelar);
    }

    /** @return Lista de boletos vendidos. */
    public List<Boleto> getBoletosVendidos() {
        return this.gestorVentas.getBoletosVendidos();
    }

    /**
     * Reemplaza el historial de boletos vendidos.
     *
     * @param boletosVendidos Nueva lista de boletos.
     */
    public void setBoletosVendidos(List<Boleto> boletosVendidos) {
        this.gestorVentas.setBoletosVendidos(boletosVendidos);
    }

    /**
     * Registra un boleto en el historial de ventas.
     *
     * @param boleto Boleto a registrar.
     */
    public void registrarBoleto(Boleto boleto) {
        this.gestorVentas.registrarBoleto(boleto);
    }
}
