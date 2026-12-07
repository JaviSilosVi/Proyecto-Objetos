/**
 * Interfaz simple para persistencia en archivos de texto (DIP / OCP).
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public interface RepositorioArchivo {

    /**
     * Guarda la información del módulo correspondiente en su archivo de texto.
     */
    void guardar();

    /**
     * Carga la información desde el archivo de texto hacia la memoria del sistema.
     *
     * @throws FormatoArchivoException Si el archivo presenta líneas corruptas o incompletas.
     */
    void cargar() throws FormatoArchivoException;
}
