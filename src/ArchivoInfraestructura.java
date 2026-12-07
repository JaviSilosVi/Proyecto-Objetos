import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Persistencia en archivo de texto para Cines, Salas, Funciones y Asientos vendidos (infraestructura.txt).
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class ArchivoInfraestructura implements RepositorioArchivo {
    private Sistema sistema;
    private String rutaArchivo;

    /**
     * Constructor del repositorio de infraestructura.
     *
     * @param sistema Instancia del sistema.
     */
    public ArchivoInfraestructura(Sistema sistema) {
        this.sistema = sistema;
        this.rutaArchivo = "infraestructura.txt";
    }

    /**
     * Guarda la jerarquía completa de cines, salas, funciones y asientos vendidos en infraestructura.txt.
     */
    @Override
    public void guardar() {
        try {
            FileWriter fw = new FileWriter(this.rutaArchivo);
            PrintWriter pw = new PrintWriter(fw);

            for (Cine cine : this.sistema.getCines().values()) {
                pw.println("CINE|" + cine.getNombreCine());

                for (Sala sala : cine.getSalas().values()) {
                    pw.println("SALA|" + cine.getNombreCine() + "|" + sala.getIdSala() + "|" +
                            sala.getFilas() + "|" + sala.getAsientosPorFila() + "|" +
                            sala.getTipoSala() + "|" + sala.getPrecioBase());

                    for (Funcion f : sala.getProgramacion()) {
                        pw.println("FUNCION|" + cine.getNombreCine() + "|" + sala.getIdSala() + "|" +
                                f.getFecha() + "|" + f.getHorarioHrs() + "|" + f.getHorarioMin() + "|" +
                                f.getPeliculaProyectada().getTitulo());

                        for (Asiento a : f.getAsientos().values()) {
                            if ("VENDIDO".equalsIgnoreCase(a.getEstadoAsiento())) {
                                pw.println("BOLETO|" + cine.getNombreCine() + "|" + sala.getIdSala() + "|" +
                                        f.getFecha() + "|" + f.getHorarioHrs() + "|" + f.getHorarioMin() + "|" +
                                        a.getIdentificador());
                            }
                        }
                    }
                }
            }
            pw.close();
        } catch (Exception e) {
            System.err.println("Error al guardar la infraestructura: " + e.getMessage());
        }
    }

    /**
     * Reconstruye desde infraestructura.txt los cines, salas, funciones y asientos vendidos.
     *
     * @throws FormatoArchivoException Si alguna línea del archivo está corrupta o incompleta.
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
                    String etiqueta = d[0];

                    try {
                        if (etiqueta.equals("CINE")) {
                            if (d.length < 2) {
                                lector.close();
                                throw new FormatoArchivoException("Linea " + numeroLinea + " corrupta en " + this.rutaArchivo);
                            }
                            this.sistema.agregaCine(new Cine(d[1]));
                        } else if (etiqueta.equals("SALA")) {
                            if (d.length < 7) {
                                lector.close();
                                throw new FormatoArchivoException("Linea " + numeroLinea + " corrupta en " + this.rutaArchivo);
                            }
                            Cine c = this.sistema.obtenerCine(d[1]);
                            Sala s = new Sala(d[2]);
                            s.generarAsientos(Integer.parseInt(d[3]), Integer.parseInt(d[4]), d[5], Double.parseDouble(d[6]));
                            c.agregaSala(d[2], s);
                        } else if (etiqueta.equals("FUNCION")) {
                            if (d.length < 7) {
                                lector.close();
                                throw new FormatoArchivoException("Linea " + numeroLinea + " corrupta en " + this.rutaArchivo);
                            }
                            Cine c = this.sistema.obtenerCine(d[1]);
                            Sala s = c.obtenerSala(d[2]);
                            Pelicula p = this.sistema.obtenerPelicula(d[6]);
                            Funcion f = new Funcion(d[3], Integer.parseInt(d[4]), Integer.parseInt(d[5]), p);
                            s.programarFuncion(f);
                        } else if (etiqueta.equals("BOLETO")) {
                            if (d.length < 7) {
                                lector.close();
                                throw new FormatoArchivoException("Linea " + numeroLinea + " corrupta en " + this.rutaArchivo);
                            }
                            Cine c = this.sistema.obtenerCine(d[1]);
                            Sala s = c.obtenerSala(d[2]);
                            int hrs = Integer.parseInt(d[4]);
                            int min = Integer.parseInt(d[5]);

                            for (Funcion f : s.getProgramacion()) {
                                if (f.getFecha().equals(d[3]) && f.getHorarioHrs() == hrs && f.getHorarioMin() == min) {
                                    Asiento asiento = f.obtenerAsiento(d[6]);
                                    if (asiento != null && "DISPONIBLE".equalsIgnoreCase(asiento.getEstadoAsiento())) {
                                        asiento.vender();
                                    }
                                }
                            }
                        }
                    } catch (FormatoArchivoException ex) {
                        throw ex;
                    } catch (Exception ex) {
                        System.out.println("Aviso al cargar linea " + numeroLinea + " de infraestructura: " + ex.getMessage());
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
