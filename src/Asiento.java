/**
 * Representa una butaca individual dentro de una sala o funcion de cine.
 *
 * @author Alejandro Mora Tapia, Chino Campos Yeshua Ismael y Salazar Riou Pablo de Jesus
 * @version 2.0
 */
public class Asiento {
    private String identificador;
    private String tipoAsiento;
    private String estadoAsiento;
    private double precio;

    public Asiento(String identificador, String tipoAsiento, double precio) {
        this.identificador = identificador;
        this.tipoAsiento = tipoAsiento;
        this.estadoAsiento = "DISPONIBLE";
        this.precio = precio;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getTipoAsiento() {
        return tipoAsiento;
    }

    public void setTipoAsiento(String tipoAsiento) {
        this.tipoAsiento = tipoAsiento;
    }

    public String getEstadoAsiento() {
        return estadoAsiento;
    }

    public void setEstadoAsiento(String estadoAsiento) {
        this.estadoAsiento = estadoAsiento;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean reservar() {
        if (this.estadoAsiento.equalsIgnoreCase("DISPONIBLE")) {
            this.estadoAsiento = "RESERVADO";
            return true;
        } else {
            return false;
        }
    }

    public boolean vender() throws AsientoOcupadoException {
        if (this.estadoAsiento.equalsIgnoreCase("VENDIDO")) {
            throw new AsientoOcupadoException("Error: El asiento " + this.identificador + " ya se encuentra vendido.");
        }
        this.estadoAsiento = "VENDIDO";
        return true;
    }
}
