/**
 * Clase base abstracta que representa a un usuario del sistema de cines.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public abstract class Usuario {
    protected String nombre;

    /**
     * Constructor de la clase Usuario.
     *
     * @param nombre Nombre del usuario.
     */
    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return Nombre del usuario.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece un nuevo nombre para el usuario.
     *
     * @param nombre Nuevo nombre del usuario.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
