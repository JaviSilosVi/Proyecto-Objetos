/**
 * Representa una butaca individual dentro de una sala o función de cine.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class Asiento {
    private String identificador;
    private String tipoAsiento;
    private String estadoAsiento;
    private double precio;

    /**
     * Constructor de la clase Asiento. Inicializa el asiento como DISPONIBLE.
     *
     * @param identificador Código del asiento (ej. A1, B3).
     * @param tipoAsiento Tipo de asiento (TRADICIONAL, VIP, etc.).
     * @param precio Precio del boleto para este asiento.
     */
    public Asiento(String identificador, String tipoAsiento, double precio) {
        this.identificador = identificador;
        this.tipoAsiento = tipoAsiento;
        this.estadoAsiento = "DISPONIBLE";
        this.precio = precio;
    }

    /** @return Identificador del asiento. */
    public String getIdentificador() {
        return identificador;
    }

    /** @param identificador Nuevo identificador del asiento. */
    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    /** @return Tipo de asiento. */
    public String getTipoAsiento() {
        return tipoAsiento;
    }

    /** @param tipoAsiento Nuevo tipo de asiento. */
    public void setTipoAsiento(String tipoAsiento) {
        this.tipoAsiento = tipoAsiento;
    }

    /** @return Estado actual del asiento (DISPONIBLE, RESERVADO, VENDIDO). */
    public String getEstadoAsiento() {
        return estadoAsiento;
    }

    /** @param estadoAsiento Nuevo estado del asiento. */
    public void setEstadoAsiento(String estadoAsiento) {
        this.estadoAsiento = estadoAsiento;
    }

    /** @return Precio del asiento. */
    public double getPrecio() {
        return precio;
    }

    /** @param precio Nuevo precio del asiento. */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Reserva temporalmente el asiento si está disponible.
     *
     * @return true si pudo reservarse, false en caso contrario.
     */
    public boolean reservar() {
        if (this.estadoAsiento.equalsIgnoreCase("DISPONIBLE")) {
            this.estadoAsiento = "RESERVADO";
            return true;
        } else {
            return false;
        }
    }

    /**
     * Marca el asiento como VENDIDO.
     *
     * @return true si la venta fue exitosa.
     * @throws AsientoOcupadoException Si el asiento ya se encontraba vendido.
     */
    public boolean vender() throws AsientoOcupadoException {
        if (this.estadoAsiento.equalsIgnoreCase("VENDIDO")) {
            throw new AsientoOcupadoException("Error: El asiento " + this.identificador + " ya se encuentra vendido.");
        }
        this.estadoAsiento = "VENDIDO";
        return true;
    }
}
