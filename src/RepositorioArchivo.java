/**
 * Interfaz simple para persistencia en archivos (DIP / OCP).
 */
public interface RepositorioArchivo {
    void guardar();
    void cargar() throws FormatoArchivoException;
}
