import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class VentanaCliente extends JFrame {
    private Sistema sistema;
    private Cliente clienteActivo;
    private VentanaLogin ventanaLogin;

    // Cine y película actualmente seleccionados
    private Cine cineSeleccionado = null;
    private Pelicula peliculaSeleccionada = null;

    // Componentes visuales
    private JComboBox<String> comboCines;
    private JComboBox<String> comboBuscador;
    private JLabel lblPeliculaActual;
    private JPanel panelCuadricula;

    public VentanaCliente(Sistema sistema, Cliente cliente, VentanaLogin ventanaLogin) {
        this.sistema = sistema;
        this.clienteActivo = cliente;
        this.ventanaLogin = ventanaLogin;

        // Configuración básica de la ventana
        this.setTitle("Sistema - Cliente");
        this.setSize(740, 540);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        this.getContentPane().setBackground(new Color(10, 15, 35));

        // Encabezado
        JPanel panelHeader = new JPanel();
        panelHeader.setBounds(0, 0, 740, 45);
        panelHeader.setBackground(new Color(15, 30, 60));
        panelHeader.setLayout(null);

        JLabel lblTitulo = new JLabel("Sistema - Cartelera de Clientes");
        lblTitulo.setBounds(20, 10, 300, 25);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 15));
        panelHeader.add(lblTitulo);
        this.add(panelHeader);

        // Selector de Cine arriba
        JLabel lblCine = new JLabel("Selecciona tu Cine:");
        lblCine.setBounds(30, 55, 140, 25);
        lblCine.setForeground(new Color(255, 215, 100));
        lblCine.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(lblCine);

        List<String> nombresCines = new ArrayList<>(sistema.getCines().keySet());
        comboCines = new JComboBox<>(nombresCines.toArray(new String[0]));
        comboCines.setBounds(165, 55, 230, 26);
        comboCines.setBackground(new Color(25, 35, 55));
        comboCines.setForeground(Color.BLACK);
        comboCines.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(comboCines);

        // Barra de búsqueda "¿Qué vamos a ver hoy?"
        JLabel lblPregunta = new JLabel("¿Qué vamos a ver hoy?");
        lblPregunta.setBounds(30, 90, 160, 25);
        lblPregunta.setForeground(new Color(100, 180, 255));
        lblPregunta.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(lblPregunta);

        comboBuscador = new JComboBox<>();
        comboBuscador.setEditable(true);
        comboBuscador.setBounds(180, 90, 215, 26);
        comboBuscador.setBackground(Color.WHITE);
        comboBuscador.setForeground(Color.BLACK);
        comboBuscador.setFont(new Font("Arial", Font.PLAIN, 12));
        this.add(comboBuscador);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(405, 90, 85, 26);
        btnBuscar.setBackground(new Color(40, 90, 140));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnBuscar);

        JButton btnFiltrar = new JButton("Filtrar");
        btnFiltrar.setBounds(498, 90, 95, 26);
        btnFiltrar.setBackground(new Color(35, 110, 120));
        btnFiltrar.setForeground(Color.WHITE);
        btnFiltrar.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnFiltrar);

        // Indicador de película seleccionada
        lblPeliculaActual = new JLabel("Película seleccionada: (Haz clic en una película abajo)");
        lblPeliculaActual.setBounds(30, 125, 650, 22);
        lblPeliculaActual.setForeground(new Color(180, 230, 150));
        lblPeliculaActual.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(lblPeliculaActual);

        // Panel contenedor de los cuadros de películas
        panelCuadricula = new JPanel();
        panelCuadricula.setBounds(30, 155, 380, 280);
        panelCuadricula.setLayout(null);
        panelCuadricula.setBackground(new Color(10, 15, 35));
        this.add(panelCuadricula);

        // Botones del lado derecho
        JButton btnHorario = new JButton("Revisar Horario");
        btnHorario.setBounds(450, 180, 220, 38);
        btnHorario.setBackground(new Color(25, 50, 85));
        btnHorario.setForeground(Color.WHITE);
        btnHorario.setFont(new Font("Arial", Font.BOLD, 13));
        this.add(btnHorario);

        JButton btnComprar = new JButton("Comprar Boleto");
        btnComprar.setBounds(450, 235, 220, 38);
        btnComprar.setBackground(new Color(30, 115, 65));
        btnComprar.setForeground(Color.WHITE);
        btnComprar.setFont(new Font("Arial", Font.BOLD, 13));
        this.add(btnComprar);

        JButton btnCartelera = new JButton("Ver Cartelera Completa");
        btnCartelera.setBounds(450, 290, 220, 35);
        btnCartelera.setBackground(new Color(50, 60, 85));
        btnCartelera.setForeground(Color.WHITE);
        btnCartelera.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnCartelera);

        JButton btnMisBoletos = new JButton("Ver Boletos Comprados");
        btnMisBoletos.setBounds(450, 340, 220, 35);
        btnMisBoletos.setBackground(new Color(80, 60, 120));
        btnMisBoletos.setForeground(Color.WHITE);
        btnMisBoletos.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnMisBoletos);

        // Botón Cerrar Sesión
        JButton btnCerrarSesion = new JButton("Cerrar sesion");
        btnCerrarSesion.setBounds(550, 440, 120, 30);
        btnCerrarSesion.setBackground(new Color(60, 20, 20));
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(btnCerrarSesion);

        // ==========================================
        // ACCIONES DE NAVEGACIÓN Y SELECCIÓN
        // ==========================================

        // Al cambiar de cine en el combo
        comboCines.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarCineSeleccionado();
            }
        });

        // Buscar Película
        ActionListener accionBuscar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Object item = comboBuscador.getEditor().getItem();
                String criterio = (item != null) ? item.toString().trim() : "";
                if (criterio.isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaCliente.this, "Selecciona o escribe el título de la película a buscar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                try {
                    Pelicula encontrada = sistema.obtenerPelicula(criterio); // throws EntidadNoEncontradaException
                    seleccionarPelicula(encontrada);
                    JOptionPane.showMessageDialog(VentanaCliente.this, 
                        "¡Película encontrada!\n" + encontrada.getTitulo() + " (" + encontrada.getClasificacion() + " - " + encontrada.getGenero() + ")", 
                        "Resultado de Búsqueda", JOptionPane.INFORMATION_MESSAGE);
                } catch (EntidadNoEncontradaException ex) {
                    JOptionPane.showMessageDialog(VentanaCliente.this, ex.getMessage(), "Película No Encontrada", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        btnBuscar.addActionListener(accionBuscar);

        // Autocompletado en vivo al escribir en comboBuscador
        JTextField editorBuscador = (JTextField) comboBuscador.getEditor().getEditorComponent();
        editorBuscador.setBackground(Color.WHITE);
        editorBuscador.setForeground(Color.BLACK);
        editorBuscador.setCaretColor(Color.BLACK);
        editorBuscador.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_UP || code == KeyEvent.VK_DOWN || code == KeyEvent.VK_ENTER || code == KeyEvent.VK_ESCAPE) {
                    return;
                }
                String texto = editorBuscador.getText();
                comboBuscador.removeAllItems();
                List<Pelicula> disponibles = obtenerPeliculasEnFunciones();
                for (Pelicula p : disponibles) {
                    if (texto.trim().isEmpty() || p.getTitulo().toLowerCase().contains(texto.trim().toLowerCase())) {
                        comboBuscador.addItem(p.getTitulo());
                    }
                }
                editorBuscador.setText(texto);
                if (!texto.trim().isEmpty() && comboBuscador.getItemCount() > 0) {
                    comboBuscador.showPopup();
                } else {
                    comboBuscador.hidePopup();
                }
            }
        });

        // Filtrar Películas en funciones
        btnFiltrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirDialogoFiltro();
            }
        });

        // Revisar Horario
        btnHorario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (peliculaSeleccionada == null) {
                    JOptionPane.showMessageDialog(VentanaCliente.this, "Por favor selecciona una película primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                revisarHorariosDePelicula(peliculaSeleccionada);
            }
        });

        // Comprar Boleto
        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (peliculaSeleccionada == null) {
                    JOptionPane.showMessageDialog(VentanaCliente.this, "Por favor selecciona una película primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                iniciarFlujoCompra(peliculaSeleccionada);
            }
        });

        // Ver Cartelera
        btnCartelera.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder sb = new StringBuilder("=== CARTELERA DISPONIBLE ===\n\n");
                for (Pelicula p : sistema.getCatalogoPeliculas().values()) {
                    sb.append("• ").append(p.getTitulo()).append(" [").append(p.getClasificacion()).append("]")
                      .append(" - ").append(p.getGenero()).append(" (").append(p.getDuracion()).append(")\n");
                }
                JOptionPane.showMessageDialog(VentanaCliente.this, sb.toString(), "Cartelera Completa", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Ver Boletos Comprados
        btnMisBoletos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarBoletosComprados();
            }
        });

        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });

        // Cargar cine inicial
        actualizarCineSeleccionado();

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                sistema.guardarCambios();
            }
        });
    }

    private void actualizarCineSeleccionado() {
        String nombreCine = (String) comboCines.getSelectedItem();
        if (nombreCine != null) {
            try {
                this.cineSeleccionado = sistema.obtenerCine(nombreCine);
            } catch (EntidadNoEncontradaException ex) {
                this.cineSeleccionado = null;
            }
        }
        cargarCuadriculaPeliculas();
        actualizarComboBuscador();
    }

    private void actualizarComboBuscador() {
        if (comboBuscador == null) return;
        comboBuscador.removeAllItems();
        List<Pelicula> disponibles = obtenerPeliculasEnFunciones();
        for (Pelicula p : disponibles) {
            comboBuscador.addItem(p.getTitulo());
        }
        comboBuscador.setSelectedIndex(-1);
    }

    private List<Pelicula> obtenerPeliculasEnFunciones() {
        Set<Pelicula> peliculasCine = new HashSet<>();
        if (cineSeleccionado != null) {
            for (Sala sala : cineSeleccionado.getSalas().values()) {
                for (Funcion f : sala.getProgramacion()) {
                    peliculasCine.add(f.getPeliculaProyectada());
                }
            }
        }
        if (!peliculasCine.isEmpty()) {
            return new ArrayList<>(peliculasCine);
        }
        return new ArrayList<>(sistema.getCatalogoPeliculas().values());
    }

    private void cargarCuadriculaPeliculas() {
        renderizarCuadricula(obtenerPeliculasEnFunciones());
    }

    private void renderizarCuadricula(List<Pelicula> listaMostrar) {
        panelCuadricula.removeAll();

        int[][] posiciones = {
            {10, 10}, {130, 10},
            {10, 130}, {130, 130},
            {250, 70}
        };

        for (int i = 0; i < posiciones.length; i++) {
            Pelicula p = (i < listaMostrar.size()) ? listaMostrar.get(i) : null;
            JPanel cuadro = crearCuadroPelicula(posiciones[i][0], posiciones[i][1], 110, 110, p);
            panelCuadricula.add(cuadro);
        }

        panelCuadricula.revalidate();
        panelCuadricula.repaint();

        if (!listaMostrar.isEmpty()) {
            seleccionarPelicula(listaMostrar.get(0));
        } else {
            peliculaSeleccionada = null;
            lblPeliculaActual.setText("No hay películas disponibles con ese criterio.");
        }
    }

    private void abrirDialogoFiltro() {
        List<Pelicula> baseFunciones = obtenerPeliculasEnFunciones();
        if (baseFunciones.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay películas disponibles para filtrar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] criterios = {"Mostrar Todas", "Por Clasificacion", "Por Genero", "Por Actor"};
        JComboBox<String> comboCriterio = new JComboBox<>(criterios);
        JComboBox<String> comboValor = new JComboBox<>();
        comboValor.addItem("-- Todas --");
        comboValor.setEnabled(false);

        comboCriterio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String crit = (String) comboCriterio.getSelectedItem();
                comboValor.removeAllItems();
                if ("Mostrar Todas".equals(crit)) {
                    comboValor.addItem("-- Todas --");
                    comboValor.setEnabled(false);
                    return;
                }

                comboValor.setEnabled(true);
                Set<String> valoresUnicos = new HashSet<>();
                for (Pelicula p : baseFunciones) {
                    if ("Por Clasificacion".equals(crit) && p.getClasificacion() != null && !p.getClasificacion().trim().isEmpty()) {
                        valoresUnicos.add(p.getClasificacion().trim());
                    } else if ("Por Genero".equals(crit) && p.getGenero() != null && !p.getGenero().trim().isEmpty()) {
                        valoresUnicos.add(p.getGenero().trim());
                    } else if ("Por Actor".equals(crit) && p.getActores() != null) {
                        for (String actor : p.getActores()) {
                            if (actor != null && !actor.trim().isEmpty()) {
                                valoresUnicos.add(actor.trim());
                            }
                        }
                    }
                }

                if (valoresUnicos.isEmpty()) {
                    comboValor.addItem("(Sin datos disponibles)");
                    comboValor.setEnabled(false);
                } else {
                    List<String> ordenados = new ArrayList<>(valoresUnicos);
                    Collections.sort(ordenados);
                    for (String val : ordenados) {
                        comboValor.addItem(val);
                    }
                }
            }
        });

        Object[] formulario = {
            "Filtrar películas en cartelera/funciones:", comboCriterio,
            "Selecciona una opción disponible:", comboValor
        };

        int opcion = JOptionPane.showConfirmDialog(this, formulario, "Filtro de Búsqueda", JOptionPane.OK_CANCEL_OPTION);
        if (opcion != JOptionPane.OK_OPTION) return;

        String criterio = (String) comboCriterio.getSelectedItem();
        if ("Mostrar Todas".equals(criterio)) {
            renderizarCuadricula(baseFunciones);
            return;
        }

        String valor = (String) comboValor.getSelectedItem();
        if (valor == null || valor.startsWith("(") || valor.startsWith("--")) {
            return;
        }

        List<Pelicula> filtradas = new ArrayList<>();
        if ("Por Clasificacion".equals(criterio)) {
            List<Pelicula> porClasif = sistema.buscarPeliculasPorClasificacion(valor);
            for (Pelicula p : baseFunciones) {
                if (porClasif.contains(p)) {
                    filtradas.add(p);
                }
            }
        } else if ("Por Actor".equals(criterio)) {
            List<Pelicula> porActor = sistema.buscarPeliculasPorActor(valor);
            for (Pelicula p : baseFunciones) {
                if (porActor.contains(p)) {
                    filtradas.add(p);
                }
            }
        } else if ("Por Genero".equals(criterio)) {
            for (Pelicula p : baseFunciones) {
                if (p.getGenero() != null && p.getGenero().toLowerCase().contains(valor.toLowerCase())) {
                    filtradas.add(p);
                }
            }
        }

        if (filtradas.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No se encontraron películas en funciones que coincidan con '" + valor + "'.",
                "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
        } else {
            renderizarCuadricula(filtradas);
        }
    }

    private void seleccionarPelicula(Pelicula p) {
        this.peliculaSeleccionada = p;
        if (p != null) {
            String cineStr = (cineSeleccionado != null) ? cineSeleccionado.getNombreCine() : "General";
            lblPeliculaActual.setText("Película: " + p.getTitulo().toUpperCase() + " [" + p.getClasificacion() + "] (" + cineStr + ")");
        }
    }

    private JPanel crearCuadroPelicula(int x, int y, int ancho, int alto, Pelicula pelicula) {
        JPanel cuadro = new JPanel();
        cuadro.setBounds(x, y, ancho, alto);
        cuadro.setLayout(null);
        cuadro.setBackground(new Color(20, 25, 45));
        cuadro.setBorder(BorderFactory.createLineBorder(new Color(70, 95, 140), 2));

        if (pelicula != null) {
            JLabel lblTituloPeli = new JLabel("<html><center>" + pelicula.getTitulo() + "</center></html>", SwingConstants.CENTER);
            lblTituloPeli.setBounds(5, 10, ancho - 10, 45);
            lblTituloPeli.setForeground(Color.WHITE);
            lblTituloPeli.setFont(new Font("Arial", Font.BOLD, 11));
            cuadro.add(lblTituloPeli);

            JLabel lblInfo = new JLabel("[" + pelicula.getClasificacion() + "] " + pelicula.getDuracion(), SwingConstants.CENTER);
            lblInfo.setBounds(5, 60, ancho - 10, 20);
            lblInfo.setForeground(new Color(150, 190, 255));
            lblInfo.setFont(new Font("Arial", Font.PLAIN, 10));
            cuadro.add(lblInfo);

            cuadro.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    seleccionarPelicula(pelicula);
                }
            });
        } else {
            JLabel lblVacio = new JLabel("Próximamente", SwingConstants.CENTER);
            lblVacio.setBounds(5, 45, ancho - 10, 20);
            lblVacio.setForeground(Color.GRAY);
            lblVacio.setFont(new Font("Arial", Font.ITALIC, 10));
            cuadro.add(lblVacio);
        }

        return cuadro;
    }

    private void revisarHorariosDePelicula(Pelicula pelicula) {
        StringBuilder info = new StringBuilder();
        String cineStr = (cineSeleccionado != null) ? cineSeleccionado.getNombreCine() : "Todos los cines";
        info.append("HORARIOS PARA: ").append(pelicula.getTitulo().toUpperCase()).append("\n");
        info.append("Cine: ").append(cineStr).append("\n\n");

        int conteo = 0;
        List<Cine> cinesConsultar = (cineSeleccionado != null) ? Collections.singletonList(cineSeleccionado) : new ArrayList<>(sistema.getCines().values());

        for (Cine cine : cinesConsultar) {
            for (Sala sala : cine.getSalas().values()) {
                for (Funcion f : sala.getProgramacion()) {
                    if (f.getPeliculaProyectada().getTitulo().equalsIgnoreCase(pelicula.getTitulo())) {
                        conteo++;
                        String hora = f.getHorarioHrs() + ":" + (f.getHorarioMin() < 10 ? "0" + f.getHorarioMin() : f.getHorarioMin());
                        info.append("• ").append(cine.getNombreCine()).append(" - ").append(sala.getIdSala())
                            .append(" (").append(sala.getTipoSala()).append(")\n")
                            .append("   Fecha: ").append(f.getFecha()).append(" a las ").append(hora).append(" hrs.")
                            .append(" | Precio: $").append(sala.getPrecioBase()).append("\n\n");
                    }
                }
            }
        }

        if (conteo == 0) {
            JOptionPane.showMessageDialog(this, "No hay funciones programadas para '" + pelicula.getTitulo() + "' en este cine.", "Sin Funciones", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, info.toString(), "Horarios Disponibles", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void iniciarFlujoCompra(Pelicula pelicula) {
        class InfoFuncion {
            Cine cine;
            Sala sala;
            Funcion funcion;
            InfoFuncion(Cine c, Sala s, Funcion f) {
                this.cine = c;
                this.sala = s;
                this.funcion = f;
            }
            @Override
            public String toString() {
                String hora = funcion.getHorarioHrs() + ":" + (funcion.getHorarioMin() < 10 ? "0" + funcion.getHorarioMin() : funcion.getHorarioMin());
                return cine.getNombreCine() + " - " + sala.getIdSala() + " (" + funcion.getFecha() + " " + hora + " hrs) - $" + sala.getPrecioBase();
            }
        }

        List<InfoFuncion> funciones = new ArrayList<>();
        List<Cine> cinesConsultar = (cineSeleccionado != null) ? Collections.singletonList(cineSeleccionado) : new ArrayList<>(sistema.getCines().values());

        for (Cine c : cinesConsultar) {
            for (Sala s : c.getSalas().values()) {
                for (Funcion f : s.getProgramacion()) {
                    if (f.getPeliculaProyectada().getTitulo().equalsIgnoreCase(pelicula.getTitulo())) {
                        funciones.add(new InfoFuncion(c, s, f));
                    }
                }
            }
        }

        if (funciones.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay funciones programadas para '" + pelicula.getTitulo() + "' en este cine.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JComboBox<InfoFuncion> comboFunciones = new JComboBox<>(funciones.toArray(new InfoFuncion[0]));
        int opcFuncion = JOptionPane.showConfirmDialog(this, comboFunciones, "Selecciona la Función Deseada:", JOptionPane.OK_CANCEL_OPTION);
        if (opcFuncion != JOptionPane.OK_OPTION) return;

        InfoFuncion eleccion = (InfoFuncion) comboFunciones.getSelectedItem();
        Funcion fElegida = eleccion.funcion;
        Sala sElegida = eleccion.sala;

        // =========================================================
        // LEER ASIENTOS REALES DE LA FUNCIÓN (donde cambian a VENDIDO)
        // =========================================================
        List<Asiento> listaAsientosFuncion = new ArrayList<>(fElegida.getAsientos().values());

        // Ordenar alfabéticamente (A1, A2, A3... B1, B2...)
        Collections.sort(listaAsientosFuncion, new Comparator<Asiento>() {
            @Override
            public int compare(Asiento a1, Asiento a2) {
                return a1.getIdentificador().compareToIgnoreCase(a2.getIdentificador());
            }
        });

        StringBuilder croquis = new StringBuilder("DISTRIBUCIÓN DE ASIENTOS (" + sElegida.getIdSala() + "):\n\n");
        List<String> asientosDisponibles = new ArrayList<>();
        int contador = 0;
        for (Asiento a : listaAsientosFuncion) {
            croquis.append("[").append(a.getIdentificador()).append(" : ").append(a.getEstadoAsiento()).append("]  ");
            if ("DISPONIBLE".equalsIgnoreCase(a.getEstadoAsiento())) {
                asientosDisponibles.add(a.getIdentificador());
            }
            contador++;
            if (contador % 4 == 0) {
                croquis.append("\n");
            }
        }

        if (asientosDisponibles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lo sentimos, todos los asientos de esta función están vendidos.", "Sala Llena", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JComboBox<String> comboAsientos = new JComboBox<>(asientosDisponibles.toArray(new String[0]));
        Object[] panelAsiento = {
            croquis.toString() + "\n\nSelecciona un asiento disponible:",
            comboAsientos
        };
        int opcAsiento = JOptionPane.showConfirmDialog(this, panelAsiento, "Selección de Asiento", JOptionPane.OK_CANCEL_OPTION);
        if (opcAsiento != JOptionPane.OK_OPTION) return;

        String asientoDeseado = (String) comboAsientos.getSelectedItem();
        Asiento asiento = fElegida.obtenerAsiento(asientoDeseado);

        if (asiento == null) {
            JOptionPane.showMessageDialog(this, "El asiento '" + asientoDeseado + "' no existe en esta sala.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!asiento.getEstadoAsiento().equalsIgnoreCase("DISPONIBLE")) {
            JOptionPane.showMessageDialog(this, 
                "El asiento '" + asientoDeseado + "' ya está " + asiento.getEstadoAsiento() + ".\nPor favor elige otro.", 
                "Asiento No Disponible", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Selección de método de pago con menú desplegable
        String[] metodos = {"Tarjeta de Crédito", "Paypal", "Transferencia Electrónica"};
        JComboBox<String> comboMetodo = new JComboBox<>(metodos);
        Object[] panelPago = {
            "Precio a pagar: $" + asiento.getPrecio() + "\nSelecciona el Método de Pago:",
            comboMetodo
        };
        int opcPago = JOptionPane.showConfirmDialog(this, panelPago, "Método de Pago", JOptionPane.OK_CANCEL_OPTION);
        if (opcPago != JOptionPane.OK_OPTION) return;
        String metodoElegido = (String) comboMetodo.getSelectedItem();

        MetodoDePago pago;
        if (metodoElegido.equals("Paypal")) {
            String correo = JOptionPane.showInputDialog(this, "Ingresa tu correo de PayPal:");
            if (correo == null || correo.trim().isEmpty()) return;
            pago = new Paypal(correo.trim());
        } else if (metodoElegido.equals("Transferencia Electrónica")) {
            String clabe = JOptionPane.showInputDialog(this, "Ingresa tu CLABE / Cuenta bancaria:");
            if (clabe == null || clabe.trim().isEmpty()) return;
            pago = new TransferenciaElectronica(clabe.trim());
        } else {
            String numTarjeta = JOptionPane.showInputDialog(this, "Ingresa tu número de Tarjeta (16 dígitos):");
            if (numTarjeta == null || numTarjeta.trim().isEmpty()) return;
            pago = new TarjetaCredito(numTarjeta.trim());
        }

        // Intentar compra (Fail-Fast con AsientoOcupadoException)
        List<Asiento> seleccion = new ArrayList<>();
        seleccion.add(asiento);

        try {
            Boleto boleto = clienteActivo.comprarBoleto(fElegida, sElegida.getIdSala(), seleccion, pago, sistema.getGestorVentas());
            if (boleto != null) {
                sistema.guardarCambios();
                JOptionPane.showMessageDialog(this, 
                    "¡COMPRA REALIZADA CON ÉXITO!\n\n" +
                    "Película: " + pelicula.getTitulo() + "\n" +
                    "Cine: " + eleccion.cine.getNombreCine() + "\n" +
                    "Sala: " + sElegida.getIdSala() + "\n" +
                    "Asiento: " + asiento.getIdentificador() + "\n" +
                    "Total Pagado: $" + boleto.getTotalPagado() + "\n\n" +
                    "¡Disfruta tu función!", 
                    "Ticket de Compra", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (AsientoOcupadoException ex) {
            JOptionPane.showMessageDialog(this, 
                "Error de Venta: " + ex.getMessage(), 
                "Asiento Ocupado", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, 
                "Error en el Pago: " + ex.getMessage(), 
                "Pago Rechazado", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarBoletosComprados() {
        List<Boleto> boletos = sistema.getBoletosVendidos();
        if (boletos == null || boletos.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Aún no se han registrado boletos comprados en esta sesión.",
                "Mis Boletos", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("=== BOLETOS COMPRADOS (" + boletos.size() + ") ===\n\n");
        for (int i = 0; i < boletos.size(); i++) {
            sb.append("--- BOLETO #").append(i + 1).append(" ---\n");
            sb.append(FormateadorBoleto.generarTextoBoleto(boletos.get(i))).append("\n\n");
        }

        JTextArea area = new JTextArea(sb.toString(), 15, 38);
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);
        JOptionPane.showMessageDialog(this, scroll, "Historial de Boletos Comprados", JOptionPane.INFORMATION_MESSAGE);
    }

    public void cerrarSesion() {
        sistema.guardarCambios();
        this.dispose();
        if (this.ventanaLogin != null) {
            this.ventanaLogin.setVisible(true);
        }
    }
}
