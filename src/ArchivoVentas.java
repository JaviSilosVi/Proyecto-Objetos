import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Persistencia en archivo de texto para el historial de boletos vendidos por cliente (ventas.txt).
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class ArchivoVentas implements RepositorioArchivo {
    private Sistema sistema;
    private String rutaArchivo;

    /**
     * Constructor del repositorio de ventas.
     *
     * @param sistema Instancia del sistema.
     */
    public ArchivoVentas(Sistema sistema) {
        this.sistema = sistema;
        this.rutaArchivo = "ventas.txt";
    }

    /**
     * Guarda el historial de boletos vendidos en el archivo ventas.txt.
     */
    @Override
    public void guardar() {
        try {
            FileWriter fw = new FileWriter(this.rutaArchivo);
            PrintWriter pw = new PrintWriter(fw);

            for (Boleto b : this.sistema.getBoletosVendidos()) {
                String titulo = (b.getInformacionPelicula() != null) ? b.getInformacionPelicula().getTitulo() : "Desconocida";
                String fecha = (b.getInformacionFuncion() != null) ? b.getInformacionFuncion().getFecha() : "0000-00-00";
                int hrs = (b.getInformacionFuncion() != null) ? b.getInformacionFuncion().getHorarioHrs() : 0;
                int min = (b.getInformacionFuncion() != null) ? b.getInformacionFuncion().getHorarioMin() : 0;

                StringBuilder asientosStr = new StringBuilder();
                List<Asiento> lista = b.getAsientosAsignados();
                for (int i = 0; i < lista.size(); i++) {
                    asientosStr.append(lista.get(i).getIdentificador());
                    if (i < lista.size() - 1) {
                        asientosStr.append(",");
                    }
                }

                pw.println("VENTA|" + b.getNombreCliente() + "|" + titulo + "|" + b.getInformacionSala() + "|" +
                        fecha + "|" + hrs + "|" + min + "|" + b.getTotalPagado() + "|" + asientosStr.toString());
            }
            pw.close();
        } catch (Exception e) {
            System.err.println("Error al guardar ventas: " + e.getMessage());
        }
    }

    /**
     * Carga el historial de ventas desde ventas.txt hacia el sistema.
     *
     * @throws FormatoArchivoException Si alguna línea del archivo está corrupta.
     */
    @Override
    public void cargar() throws FormatoArchivoException {
        File archivo = new File(this.rutaArchivo);
        if (!archivo.exists()) {
            return;
        }

        try {
            Scanner lector = new Scanner(archivo);
            int numeroLinea = 1;

            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();
                if (!linea.isEmpty()) {
                    String[] d = linea.split("\\|");
                    if (d.length < 9 || !d[0].equals("VENTA")) {
                        lector.close();
                        throw new FormatoArchivoException("Linea " + numeroLinea + " corrupta en " + this.rutaArchivo);
                    }

                    try {
                        String nombreCliente = d[1];
                        String tituloPeli = d[2];
                        String idSala = d[3];
                        String fecha = d[4];
                        int hrs = Integer.parseInt(d[5]);
                        int min = Integer.parseInt(d[6]);
                        double total = Double.parseDouble(d[7]);
                        String[] idsAsientos = d[8].split(",");

                        Pelicula peli = null;
                        try {
                            peli = this.sistema.obtenerPelicula(tituloPeli);
                        } catch (EntidadNoEncontradaException ex) {
                            peli = new Pelicula(tituloPeli, "0:00", "A", "General", "N/A", new ArrayList<>(), "");
                        }

                        Funcion func = new Funcion(fecha, hrs, min, peli);
                        List<Asiento> asientos = new ArrayList<>();
                        double precioUnitario = (idsAsientos.length > 0) ? (total / idsAsientos.length) : total;
                        for (String idA : idsAsientos) {
                            Asiento a = new Asiento(idA.trim(), "TRADICIONAL", precioUnitario);
                            a.vender();
                            asientos.add(a);
                        }

                        Boleto b = new Boleto(peli, idSala, func, asientos, null);
                        b.setNombreCliente(nombreCliente);
                        b.setTotalPagado(total);
                        this.sistema.registrarBoleto(b);
                    } catch (Exception ex) {
                        System.out.println("Aviso al cargar venta en linea " + numeroLinea + ": " + ex.getMessage());
                    }
                }
                numeroLinea++;
            }
            lector.close();
        } catch (FileNotFoundException e) {
            System.err.println("No se encontro el archivo " + this.rutaArchivo);
        }
    }
}
