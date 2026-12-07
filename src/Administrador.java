/**
 * Representa a un administrador del sistema de cines con credenciales de PIN.
 * Permite validar acceso y gestionar peliculas, cines, salas y funciones.
 *
 * @author Alejandro Mora Tapia, Chino Campos Yeshua Ismael y Salazar Riou Pablo de Jesus
 * @version 2.0
 */
public class Administrador extends Usuario {
    private String pinAcceso;

    public Administrador(String nombre, String pinAcceso) {
        super(nombre);
        this.pinAcceso = pinAcceso;
    }

    public String getPinAcceso() {
        return pinAcceso;
    }

    public void setPinAcceso(String pinAcceso) {
        this.pinAcceso = pinAcceso;
    }

    public static void validarFormatoPin(String pin) {
        if (pin == null || !pin.trim().matches("\\d{4}")) {
            throw new IllegalArgumentException("El PIN debe tener exactamente 4 dígitos numéricos (ej. 1234).");
        }
    }

    public boolean validarPin(String pinIngresado) {
        if (pinIngresado == null || pinIngresado.trim().isEmpty()) {
            throw new IllegalArgumentException("El PIN ingresado no puede ser nulo ni vacío.");
        }
        return this.pinAcceso != null && this.pinAcceso.equals(pinIngresado.trim());
    }

    public void registraPelicula(Pelicula nuevaPelicula, Sistema sistemaActivo) {
        if (sistemaActivo != null) {
            sistemaActivo.agregarPelicula(nuevaPelicula);
        }
    }

    public boolean modificaPelicula(String tituloActual, Pelicula modificacion, Sistema sistemaActivo) throws EntidadNoEncontradaException {
        if (sistemaActivo != null) {
            return sistemaActivo.modificarPelicula(tituloActual, modificacion);
        } else {
            return false;
        }
    }

    public boolean eliminarPelicula(String tituloElimina, Sistema sistemaActivo) throws EntidadNoEncontradaException {
        if (sistemaActivo != null) {
            return sistemaActivo.eliminarPelicula(tituloElimina);
        } else {
            return false;
        }
    }

    public Pelicula obtenerPelicula(String titulo, Sistema sistemaActivo) throws EntidadNoEncontradaException {
        if (sistemaActivo != null) {
            return sistemaActivo.obtenerPelicula(titulo);
        } else {
            return null;
        }
    }

    public boolean programarFuncion(String idCine, String idSala, Funcion nuevaFuncion, Sistema sistemaActivo)
            throws EntidadNoEncontradaException, ConflictoHorarioException {
        if (sistemaActivo != null) {
            return sistemaActivo.programarFuncion(idCine, idSala, nuevaFuncion);
        } else {
            return false;
        }
    }

    public boolean eliminarFuncion(String idCine, String idSala, Funcion funcionACancelar, Sistema sistemaActivo)
            throws EntidadNoEncontradaException {
        if (sistemaActivo != null) {
            return sistemaActivo.cancelarFuncion(idCine, idSala, funcionACancelar);
        } else {
            return false;
        }
    }

    public boolean modificarFuncion(String idCine, String idSala, Funcion funcionActual, Funcion funcionModificada, Sistema sistemaActivo)
            throws EntidadNoEncontradaException, ConflictoHorarioException {
        if (sistemaActivo != null) {
            return sistemaActivo.modificarFuncion(idCine, idSala, funcionActual.getFecha(), funcionActual.getHorarioHrs(), funcionModificada);
        } else {
            return false;
        }
    }
}
