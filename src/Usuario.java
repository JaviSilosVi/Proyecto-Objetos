/**
 * Clase base abstracta que representa a un usuario del sistema de cines.
 *
 * @author Alejandro Mora Tapia, Chino Campos Yeshua Ismael y Salazar Riou Pablo de Jesus
 * @version 2.0
 */
public abstract class Usuario {
    protected String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
