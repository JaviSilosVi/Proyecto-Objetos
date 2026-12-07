import java.util.HashMap;
import java.util.Map;

/**
 * Servicio con Responsabilidad Única (SRP) encargado de gestionar
 * el registro de administradores y la verificación de sus PINs de acceso.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class ServicioAutenticacion {
    private Map<String, Administrador> administradores;

    /**
     * Constructor por defecto. Inicializa el mapa de administradores.
     */
    public ServicioAutenticacion() {
        this.administradores = new HashMap<>();
    }

    /**
     * Registra un administrador en el sistema usando su nombre en minúsculas como clave.
     *
     * @param admin El objeto Administrador a registrar.
     */
    public void registrarAdministrador(Administrador admin) {
        if (admin != null) {
            this.administradores.put(admin.getNombre().toLowerCase(), admin);
        }
    }

    /**
     * Autentica a un administrador validando su nombre de usuario y PIN.
     *
     * @param nombre Nombre de usuario del administrador.
     * @param pin PIN secreto de 4 dígitos.
     * @return El objeto Administrador si las credenciales son válidas, o null en caso contrario.
     */
    public Administrador autenticarAdmin(String nombre, String pin) {
        if (nombre == null || pin == null) {
            return null;
        }
        Administrador admin = this.administradores.get(nombre.trim().toLowerCase());
        if (admin != null && admin.validarPin(pin.trim())) {
            return admin;
        }
        return null;
    }

    /**
     * Obtiene el mapa completo de administradores registrados.
     *
     * @return Mapa de administradores.
     */
    public Map<String, Administrador> getAdministradores() {
        return this.administradores;
    }
}
