import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

/**
 * Panel grafico de administracion para gestionar Cines, Salas, Peliculas y Funciones.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class VentanaAdmin extends JFrame {
    private Sistema sistema;
    private Administrador adminActivo;
    private VentanaLogin ventanaLogin;

    // Estado actual de la vista
    private String seccionActual = "CINES"; // CINES, SALAS, PELICULAS, FUNCIONES
    private Cine cineSeleccionado = null;

    // Componentes de la interfaz
    private JLabel lblSubtitulo;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnCines;
    private JButton btnSalas;
    private JButton btnPeliculas;
    private JButton btnFunciones;
    private JButton btnAnadir;
    private JButton btnModificar;
    private JButton btnEliminar;

    /**
     * Constructor del panel de administración.
     *
     * @param sistema Instancia principal del sistema.
     * @param admin Administrador autenticado que inició sesión.
     * @param ventanaLogin Referencia a la ventana de login para regresar al cerrar sesión.
     */
    public VentanaAdmin(Sistema sistema, Administrador admin, VentanaLogin ventanaLogin) {
        this.sistema = sistema;
        this.adminActivo = admin;
        this.ventanaLogin = ventanaLogin;

        // Configuración básica de la ventana
        this.setTitle("Sistema - Cine (Administrador)");
        this.setSize(750, 520);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        this.getContentPane().setBackground(new Color(10, 15, 35));

        // Encabezado
        JPanel panelHeader = new JPanel();
        panelHeader.setBounds(0, 0, 750, 45);
        panelHeader.setBackground(new Color(15, 30, 60));
        panelHeader.setLayout(null);

        JLabel lblTitulo = new JLabel("Sistema - Cine (Panel de Administración)");
        lblTitulo.setBounds(20, 10, 350, 25);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 15));
        panelHeader.add(lblTitulo);
        this.add(panelHeader);

        // Saludo personalizado con el nombre del admin logueado
        JLabel lblBienvenido = new JLabel("Bienvenido Administrador: " + (admin != null ? admin.getNombre() : "Admin"));
        lblBienvenido.setBounds(25, 55, 350, 25);
        lblBienvenido.setForeground(new Color(100, 180, 255));
        lblBienvenido.setFont(new Font("Arial", Font.BOLD, 14));
        this.add(lblBienvenido);

        // Subtítulo indicador de cine activo
        lblSubtitulo = new JLabel("Cine activo: (Ninguno seleccionado)");
        lblSubtitulo.setBounds(25, 80, 450, 20);
        lblSubtitulo.setForeground(new Color(180, 220, 150));
        lblSubtitulo.setFont(new Font("Arial", Font.ITALIC, 12));
        this.add(lblSubtitulo);

        // Etiqueta "Opciones a modificar"
        JLabel lblOpciones = new JLabel("  Opciones a modificar");
        lblOpciones.setBounds(25, 110, 160, 28);
        lblOpciones.setOpaque(true);
        lblOpciones.setBackground(new Color(18, 55, 75));
        lblOpciones.setForeground(new Color(120, 220, 210));
        lblOpciones.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(lblOpciones);

        // Botones del panel izquierdo
        btnCines = new JButton("1. Cines");
        btnCines.setBounds(35, 150, 140, 32);
        btnCines.setBackground(new Color(60, 110, 160));
        btnCines.setForeground(Color.WHITE);
        btnCines.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(btnCines);

        btnSalas = new JButton("2. Salas");
        btnSalas.setBounds(35, 195, 140, 32);
        btnSalas.setBackground(new Color(80, 95, 115));
        btnSalas.setForeground(Color.WHITE);
        btnSalas.setFont(new Font("Arial", Font.BOLD, 12));
        btnSalas.setEnabled(false); // Se activa al elegir un cine
        this.add(btnSalas);

        btnPeliculas = new JButton("3. Peliculas");
        btnPeliculas.setBounds(35, 240, 140, 32);
        btnPeliculas.setBackground(new Color(80, 95, 115));
        btnPeliculas.setForeground(Color.WHITE);
        btnPeliculas.setFont(new Font("Arial", Font.BOLD, 12));
        btnPeliculas.setEnabled(false);
        this.add(btnPeliculas);

        btnFunciones = new JButton("4. Funciones");
        btnFunciones.setBounds(35, 285, 140, 32);
        btnFunciones.setBackground(new Color(80, 95, 115));
        btnFunciones.setForeground(Color.WHITE);
        btnFunciones.setFont(new Font("Arial", Font.BOLD, 12));
        btnFunciones.setEnabled(false);
        this.add(btnFunciones);

        // Tabla dinámica a la derecha
        modeloTabla = new DefaultTableModel();
        tabla = new JTable(modeloTabla);
        tabla.setBackground(new Color(25, 35, 50));
        tabla.setForeground(Color.WHITE);
        tabla.setFont(new Font("Arial", Font.PLAIN, 12));
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBackground(new Color(30, 50, 80));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBounds(210, 110, 500, 250);
        this.add(scrollTabla);

        // Botón "Seleccionar Cine" (para vincular las salas y funciones al cine marcado en la tabla)
        JButton btnSeleccionarCine = new JButton("Usar Cine marcado");
        btnSeleccionarCine.setBounds(210, 375, 130, 30);
        btnSeleccionarCine.setBackground(new Color(40, 100, 70));
        btnSeleccionarCine.setForeground(Color.WHITE);
        btnSeleccionarCine.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnSeleccionarCine);

        // Botón "Añadir"
        btnAnadir = new JButton("+ Añadir");
        btnAnadir.setBounds(345, 375, 115, 30);
        btnAnadir.setBackground(new Color(30, 80, 130));
        btnAnadir.setForeground(Color.WHITE);
        btnAnadir.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnAnadir);

        // Botón "Modificar" (ubicado entre Añadir y Eliminar)
        btnModificar = new JButton("Modificar");
        btnModificar.setBounds(465, 375, 120, 30);
        btnModificar.setBackground(new Color(165, 105, 20));
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnModificar);

        // Botón "Eliminar" (con manejo de excepciones defensivas)
        btnEliminar = new JButton("- Eliminar");
        btnEliminar.setBounds(590, 375, 120, 30);
        btnEliminar.setBackground(new Color(120, 40, 40));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnEliminar);

        // Botón Cerrar Sesión
        JButton btnCerrarSesion = new JButton("Cerrar sesion");
        btnCerrarSesion.setBounds(580, 435, 130, 30);
        btnCerrarSesion.setBackground(new Color(50, 20, 20));
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(btnCerrarSesion);

        // ==========================================
        // LISTENERS DE NAVEGACIÓN Y TABLA
        // ==========================================

        btnCines.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarCines();
            }
        });

        btnSalas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarSalas();
            }
        });

        btnPeliculas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarPeliculas();
            }
        });

        btnFunciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarFunciones();
            }
        });

        btnSeleccionarCine.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0 && seccionActual.equals("CINES")) {
                    String nombreCine = (String) modeloTabla.getValueAt(fila, 0);
                    try {
                        cineSeleccionado = sistema.obtenerCine(nombreCine);
                        lblSubtitulo.setText("Cine activo: " + cineSeleccionado.getNombreCine().toUpperCase());
                        btnSalas.setEnabled(true);
                        btnPeliculas.setEnabled(true);
                        btnFunciones.setEnabled(true);
                        btnSalas.setBackground(new Color(60, 110, 160));
                        btnPeliculas.setBackground(new Color(60, 110, 160));
                        btnFunciones.setBackground(new Color(60, 110, 160));
                        JOptionPane.showMessageDialog(VentanaAdmin.this, 
                            "Cine '" + cineSeleccionado.getNombreCine() + "' seleccionado.\nAhora puedes gestionar sus Salas, Películas y Funciones.", 
                            "Cine Activo", JOptionPane.INFORMATION_MESSAGE);
                    } catch (EntidadNoEncontradaException ex) {
                        JOptionPane.showMessageDialog(VentanaAdmin.this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(VentanaAdmin.this, "Por favor selecciona un cine de la tabla primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        btnAnadir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarAnadir();
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarModificar();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarEliminar();
            }
        });

        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });

        // Mostrar Cines por defecto al abrir
        mostrarCines();

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                sistema.guardarCambios();
            }
        });
    }

    // ==========================================
    // MÉTODOS PARA CARGAR DATOS EN LA TABLA
    // ==========================================

    private void mostrarCines() {
        seccionActual = "CINES";
        btnAnadir.setText("+ Añadir Cine");
        btnModificar.setText("Modificar Cine");
        btnEliminar.setText("- Eliminar Cine");

        String[] columnas = {"Nombre del Cine", "Total de Salas Registradas"};
        modeloTabla.setDataVector(null, columnas);

        for (Cine c : sistema.getCines().values()) {
            modeloTabla.addRow(new Object[]{c.getNombreCine(), c.getSalas().size()});
        }
    }

    private void mostrarSalas() {
        if (cineSeleccionado == null) return;
        seccionActual = "SALAS";
        btnAnadir.setText("+ Añadir Sala");
        btnModificar.setText("Modificar Sala");
        btnEliminar.setText("- Eliminar Sala");

        String[] columnas = {"ID Sala", "Tipo de Sala", "Total Asientos", "Precio Base"};
        modeloTabla.setDataVector(null, columnas);

        for (Sala s : cineSeleccionado.getSalas().values()) {
            modeloTabla.addRow(new Object[]{s.getIdSala(), s.getTipoSala(), s.getTotalAsientos(), "$" + s.getPrecioBase()});
        }
    }

    private void mostrarPeliculas() {
        seccionActual = "PELICULAS";
        btnAnadir.setText("+ Añadir Película");
        btnModificar.setText("Modificar Película");
        btnEliminar.setText("- Eliminar Película");

        String[] columnas = {"Título", "Clasificación", "Duración", "Género"};
        modeloTabla.setDataVector(null, columnas);

        for (Pelicula p : sistema.getCatalogoPeliculas().values()) {
            modeloTabla.addRow(new Object[]{p.getTitulo(), p.getClasificacion(), p.getDuracion(), p.getGenero()});
        }
    }

    private void mostrarFunciones() {
        if (cineSeleccionado == null) return;
        seccionActual = "FUNCIONES";
        btnAnadir.setText("+ Programar Función");
        btnModificar.setText("Modificar Función");
        btnEliminar.setText("- Cancelar Función");

        String[] columnas = {"Sala", "Película Proyectada", "Fecha", "Horario"};
        modeloTabla.setDataVector(null, columnas);

        for (Sala s : cineSeleccionado.getSalas().values()) {
            for (Funcion f : s.getProgramacion()) {
                String horario = f.getHorarioHrs() + ":" + (f.getHorarioMin() < 10 ? "0" + f.getHorarioMin() : f.getHorarioMin());
                modeloTabla.addRow(new Object[]{s.getIdSala(), f.getPeliculaProyectada().getTitulo(), f.getFecha(), horario});
            }
        }
    }

    // ==========================================
    // DIÁLOGOS DE AÑADIR (PERSISTENCIA EN MEMORIA)
    // ==========================================

    private void ejecutarAnadir() {
        switch (seccionActual) {
            case "CINES":
                String nombreCine = JOptionPane.showInputDialog(this, "Nombre del nuevo Cine (ej. Cinemex Plaza):");
                if (nombreCine == null) return;
                nombreCine = nombreCine.trim();
                if (nombreCine.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "El nombre del cine no puede estar vacío.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                for (Cine c : sistema.getCines().values()) {
                    if (c.getNombreCine().equalsIgnoreCase(nombreCine)) {
                        JOptionPane.showMessageDialog(this, "Ya existe un cine registrado con el nombre '" + nombreCine + "'.", "Cine Duplicado", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
                sistema.agregaCine(new Cine(nombreCine));
                sistema.guardarCambios();
                JOptionPane.showMessageDialog(this, "¡Cine '" + nombreCine + "' registrado exitosamente!");
                mostrarCines();
                break;

            case "SALAS":
                if (cineSeleccionado == null) {
                    JOptionPane.showMessageDialog(this, "Primero selecciona un cine.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                abrirDialogoNuevaSala();
                break;

            case "PELICULAS":
                abrirDialogoNuevaPelicula();
                break;

            case "FUNCIONES":
                if (cineSeleccionado == null) {
                    JOptionPane.showMessageDialog(this, "Primero selecciona un cine.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                abrirDialogoNuevaFuncion();
                break;
        }
    }

    private void abrirDialogoNuevaSala() {
        JTextField txtId = new JTextField();
        JTextField txtFilas = new JTextField();
        JTextField txtCols = new JTextField();
        String[] tiposSala = {"TRADICIONAL", "VIP", "3D", "IMAX"};
        JComboBox<String> comboTipo = new JComboBox<>(tiposSala);
        JTextField txtPrecio = new JTextField();

        Object[] formulario = {
            "ID de la Sala (ej. Sala 2):", txtId,
            "Número de Filas:", txtFilas,
            "Asientos por Fila:", txtCols,
            "Tipo de Sala:", comboTipo,
            "Precio Base ($):", txtPrecio
        };

        int opcion = JOptionPane.showConfirmDialog(this, formulario, "Añadir Nueva Sala a " + cineSeleccionado.getNombreCine(), JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            try {
                String idSala = txtId.getText().trim();
                int filas = Integer.parseInt(txtFilas.getText().trim());
                int cols = Integer.parseInt(txtCols.getText().trim());
                String tipo = (String) comboTipo.getSelectedItem();
                double precio = Double.parseDouble(txtPrecio.getText().trim());

                if (idSala.isEmpty()) throw new IllegalArgumentException("El ID de la sala no puede estar vacío.");
                for (String key : cineSeleccionado.getSalas().keySet()) {
                    if (key.equalsIgnoreCase(idSala)) {
                        throw new IllegalArgumentException("Ya existe una sala con el ID '" + idSala + "' en este cine.");
                    }
                }

                Sala nuevaSala = new Sala(idSala);
                nuevaSala.generarAsientos(filas, cols, tipo, precio);
                cineSeleccionado.agregaSala(idSala, nuevaSala);
                sistema.guardarCambios();

                JOptionPane.showMessageDialog(this, "¡Sala '" + idSala + "' (" + tipo + ") agregada con " + (filas * cols) + " asientos!");
                mostrarSalas();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en los datos de la sala: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void abrirDialogoNuevaPelicula() {
        JTextField txtTitulo = new JTextField();
        JTextField txtDuracion = new JTextField();
        String[] clasificaciones = {"A", "B", "B15", "C"};
        JComboBox<String> comboClasif = new JComboBox<>(clasificaciones);
        String[] generos = {"Accion", "Animacion / Comedia", "Comedia", "Drama", "Terror", "Ciencia Ficcion", "Aventura"};
        JComboBox<String> comboGenero = new JComboBox<>(generos);
        comboGenero.setEditable(true);
        JTextField txtDirector = new JTextField();

        Object[] formulario = {
            "Título de la Película:", txtTitulo,
            "Duración (ej. 2:05):", txtDuracion,
            "Clasificación:", comboClasif,
            "Género:", comboGenero,
            "Director:", txtDirector
        };

        int opcion = JOptionPane.showConfirmDialog(this, formulario, "Registrar Película en Catálogo", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            String tit = txtTitulo.getText().trim();
            String dur = txtDuracion.getText().trim();
            String dir = txtDirector.getText().trim();
            String genero = comboGenero.getSelectedItem() != null ? comboGenero.getSelectedItem().toString().trim() : "";
            if (tit.isEmpty() || dur.isEmpty() || dir.isEmpty() || genero.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos (Título, Duración, Género y Director) son obligatorios.", "Datos Incompletos", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!dur.matches("\\d{1,2}:\\d{2}")) {
                JOptionPane.showMessageDialog(this, "La duración debe tener el formato H:MM (ej. 1:45 o 2:05).", "Formato Inválido", JOptionPane.ERROR_MESSAGE);
                return;
            }
            for (Pelicula pExist : sistema.getCatalogoPeliculas().values()) {
                if (pExist.getTitulo().equalsIgnoreCase(tit)) {
                    JOptionPane.showMessageDialog(this, "Ya existe una película registrada con el título '" + tit + "'.", "Película Duplicada", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            String clasif = (String) comboClasif.getSelectedItem();
            Pelicula peli = new Pelicula(tit, dur, clasif,
                genero, dir, new ArrayList<>(), "Sinopsis pendiente");
            sistema.agregarPelicula(peli);
            sistema.guardarCambios();
            JOptionPane.showMessageDialog(this, "¡Película '" + tit + "' agregada al catálogo!");
            mostrarPeliculas();
        }
    }

    private void abrirDialogoNuevaFuncion() {
        if (cineSeleccionado.getSalas().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Este cine no tiene salas registradas. Agrega una sala primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (sistema.getCatalogoPeliculas().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay películas en catálogo. Registra una película primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] salasDisponibles = cineSeleccionado.getSalas().keySet().toArray(new String[0]);
        JComboBox<String> comboSala = new JComboBox<>(salasDisponibles);

        String[] pelisDisponibles = sistema.getCatalogoPeliculas().keySet().toArray(new String[0]);
        JComboBox<String> comboPelicula = new JComboBox<>(pelisDisponibles);

        JTextField txtFecha = new JTextField();
        JTextField txtHora = new JTextField();
        JTextField txtMinutos = new JTextField();

        Object[] formulario = {
            "Sala en este cine:", comboSala,
            "Película a proyectar:", comboPelicula,
            "Fecha (AAAA-MM-DD):", txtFecha,
            "Hora (0-23):", txtHora,
            "Minutos (0-59):", txtMinutos
        };

        int opcion = JOptionPane.showConfirmDialog(this, formulario, "Programar Función", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            try {
                String idSala = (String) comboSala.getSelectedItem();
                String titPeli = (String) comboPelicula.getSelectedItem();
                String fecha = txtFecha.getText().trim();
                int hora = Integer.parseInt(txtHora.getText().trim());
                int min = Integer.parseInt(txtMinutos.getText().trim());

                // Validación con excepciones defensivas
                Sala sala = cineSeleccionado.obtenerSala(idSala); // Lanza EntidadNoEncontradaException si no existe
                Pelicula peli = sistema.obtenerPelicula(titPeli); // Lanza EntidadNoEncontradaException si no existe

                Funcion nuevaF = new Funcion(fecha, hora, min, peli);
                sala.programarFuncion(nuevaF); // Lanza ConflictoHorarioException si se empalma
                sistema.guardarCambios();

                JOptionPane.showMessageDialog(this, "¡Función programada con éxito en " + sala.getIdSala() + " a las " + hora + ":" + (min < 10 ? "0" + min : min) + " hrs!");
                mostrarFunciones();
            } catch (EntidadNoEncontradaException ex) {
                JOptionPane.showMessageDialog(this, "Entidad no encontrada: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (ConflictoHorarioException ex) {
                JOptionPane.showMessageDialog(this, "Conflicto de Horario: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ==========================================
    // DIÁLOGOS DE MODIFICAR CON VALORES ACTUALES
    // ==========================================

    private void ejecutarModificar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Por favor selecciona una fila de la tabla para modificar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        switch (seccionActual) {
            case "CINES":
                modificarCineSeleccionado(fila);
                break;
            case "SALAS":
                modificarSalaSeleccionada(fila);
                break;
            case "PELICULAS":
                modificarPeliculaSeleccionada(fila);
                break;
            case "FUNCIONES":
                modificarFuncionSeleccionada(fila);
                break;
        }
    }

    private void modificarCineSeleccionado(int fila) {
        String nombreActual = (String) modeloTabla.getValueAt(fila, 0);
        try {
            Cine cineActual = sistema.obtenerCine(nombreActual);
            JTextField txtNuevoNombre = new JTextField(cineActual.getNombreCine());

            Object[] formulario = {
                "Nombre actual: " + cineActual.getNombreCine(),
                "Nuevo nombre del Cine:", txtNuevoNombre
            };

            int opcion = JOptionPane.showConfirmDialog(this, formulario, "Modificar Cine", JOptionPane.OK_CANCEL_OPTION);
            if (opcion == JOptionPane.OK_OPTION) {
                String nuevoNombre = txtNuevoNombre.getText().trim();
                if (nuevoNombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                cineActual.setNombreCine(nuevoNombre);
                sistema.modificarCine(nombreActual, cineActual);
                sistema.guardarCambios();

                if (cineSeleccionado != null && cineSeleccionado == cineActual) {
                    lblSubtitulo.setText("Cine activo: " + cineSeleccionado.getNombreCine().toUpperCase());
                }
                JOptionPane.showMessageDialog(this, "¡Cine modificado con éxito a '" + nuevoNombre + "'!");
                mostrarCines();
            }
        } catch (EntidadNoEncontradaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarSalaSeleccionada(int fila) {
        if (cineSeleccionado == null) return;
        String idActual = (String) modeloTabla.getValueAt(fila, 0);

        try {
            Sala salaActual = cineSeleccionado.obtenerSala(idActual);

            JTextField txtNuevoId = new JTextField(salaActual.getIdSala());
            JTextField txtFilas = new JTextField(String.valueOf(salaActual.getFilas()));
            JTextField txtCols = new JTextField(String.valueOf(salaActual.getAsientosPorFila()));
            String[] tiposSala = {"TRADICIONAL", "VIP", "3D", "IMAX"};
            JComboBox<String> comboTipo = new JComboBox<>(tiposSala);
            comboTipo.setSelectedItem(salaActual.getTipoSala());
            JTextField txtPrecio = new JTextField(String.valueOf(salaActual.getPrecioBase()));

            Object[] formulario = {
                "Valores actuales -> ID: " + salaActual.getIdSala() + " | Tipo: " + salaActual.getTipoSala() + " | Precio: $" + salaActual.getPrecioBase(),
                "Nuevo ID de Sala:", txtNuevoId,
                "Número de Filas:", txtFilas,
                "Asientos por Fila:", txtCols,
                "Tipo de Sala:", comboTipo,
                "Precio Base ($):", txtPrecio
            };

            int opcion = JOptionPane.showConfirmDialog(this, formulario, "Modificar Sala (" + idActual + ")", JOptionPane.OK_CANCEL_OPTION);
            if (opcion == JOptionPane.OK_OPTION) {
                String nuevoId = txtNuevoId.getText().trim();
                int filas = Integer.parseInt(txtFilas.getText().trim());
                int cols = Integer.parseInt(txtCols.getText().trim());
                String nuevoTipo = (String) comboTipo.getSelectedItem();
                double nuevoPrecio = Double.parseDouble(txtPrecio.getText().trim());

                if (nuevoId.isEmpty()) throw new IllegalArgumentException("El ID no puede estar vacío.");

                Sala salaActualizada = new Sala(nuevoId);
                salaActualizada.generarAsientos(filas, cols, nuevoTipo, nuevoPrecio);
                salaActualizada.setProgramacion(salaActual.getProgramacion());

                cineSeleccionado.modificaSala(idActual, nuevoId, salaActualizada);
                sistema.guardarCambios();

                JOptionPane.showMessageDialog(this, "¡Sala modificada con éxito!");
                mostrarSalas();
            }
        } catch (EntidadNoEncontradaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarPeliculaSeleccionada(int fila) {
        String tituloActual = (String) modeloTabla.getValueAt(fila, 0);

        try {
            Pelicula peliActual = sistema.obtenerPelicula(tituloActual);

            JTextField txtTitulo = new JTextField(peliActual.getTitulo());
            JTextField txtDuracion = new JTextField(peliActual.getDuracion());
            String[] clasificaciones = {"A", "B", "B15", "C"};
            JComboBox<String> comboClasif = new JComboBox<>(clasificaciones);
            comboClasif.setSelectedItem(peliActual.getClasificacion());

            String[] generos = {"Accion", "Animacion / Comedia", "Comedia", "Drama", "Terror", "Ciencia Ficcion", "Aventura"};
            JComboBox<String> comboGenero = new JComboBox<>(generos);
            comboGenero.setEditable(true);
            comboGenero.setSelectedItem(peliActual.getGenero());

            JTextField txtDirector = new JTextField(peliActual.getDirector());

            Object[] formulario = {
                "Película actual: " + peliActual.getTitulo() + " (" + peliActual.getClasificacion() + ")",
                "Nuevo Título:", txtTitulo,
                "Nueva Duración:", txtDuracion,
                "Nueva Clasificación:", comboClasif,
                "Nuevo Género:", comboGenero,
                "Nuevo Director:", txtDirector
            };

            int opcion = JOptionPane.showConfirmDialog(this, formulario, "Modificar Película", JOptionPane.OK_CANCEL_OPTION);
            if (opcion == JOptionPane.OK_OPTION) {
                String nuevoTit = txtTitulo.getText().trim();
                String nuevaDur = txtDuracion.getText().trim();
                String nuevoDir = txtDirector.getText().trim();
                String genero = comboGenero.getSelectedItem() != null ? comboGenero.getSelectedItem().toString().trim() : "";
                if (nuevoTit.isEmpty() || nuevaDur.isEmpty() || nuevoDir.isEmpty() || genero.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Título, Duración, Género y Director no pueden estar vacíos.", "Datos Incompletos", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!nuevaDur.matches("\\d{1,2}:\\d{2}")) {
                    JOptionPane.showMessageDialog(this, "La duración debe tener el formato H:MM (ej. 1:45 o 2:05).", "Formato Inválido", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String clasif = (String) comboClasif.getSelectedItem();

                Pelicula modificada = new Pelicula(
                    nuevoTit,
                    nuevaDur,
                    clasif,
                    genero,
                    nuevoDir,
                    peliActual.getActores(),
                    peliActual.getSinopsis()
                );

                sistema.modificarPelicula(tituloActual, modificada);
                sistema.guardarCambios();

                JOptionPane.showMessageDialog(this, "¡Película '" + nuevoTit + "' actualizada con éxito!");
                mostrarPeliculas();
            }
        } catch (EntidadNoEncontradaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarFuncionSeleccionada(int fila) {
        if (cineSeleccionado == null) return;
        String salaIdActual = (String) modeloTabla.getValueAt(fila, 0);
        String fechaActual = (String) modeloTabla.getValueAt(fila, 2);
        String horaStr = (String) modeloTabla.getValueAt(fila, 3);
        int horaActual = Integer.parseInt(horaStr.split(":")[0]);

        try {
            Sala salaActual = cineSeleccionado.obtenerSala(salaIdActual);
            Funcion funcionActual = null;
            for (Funcion f : salaActual.getProgramacion()) {
                if (f.getFecha().equals(fechaActual) && f.getHorarioHrs() == horaActual) {
                    funcionActual = f;
                    break;
                }
            }

            if (funcionActual == null) {
                JOptionPane.showMessageDialog(this, "No se encontró la función seleccionada.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String[] salasDisponibles = cineSeleccionado.getSalas().keySet().toArray(new String[0]);
            JComboBox<String> comboSala = new JComboBox<>(salasDisponibles);
            comboSala.setSelectedItem(salaIdActual);

            String[] pelisDisponibles = sistema.getCatalogoPeliculas().keySet().toArray(new String[0]);
            JComboBox<String> comboPelicula = new JComboBox<>(pelisDisponibles);
            comboPelicula.setSelectedItem(funcionActual.getPeliculaProyectada().getTitulo());

            JTextField txtFecha = new JTextField(funcionActual.getFecha());
            JTextField txtHora = new JTextField(String.valueOf(funcionActual.getHorarioHrs()));
            JTextField txtMin = new JTextField(String.valueOf(funcionActual.getHorarioMin()));

            Object[] formulario = {
                "Función actual -> " + funcionActual.getPeliculaProyectada().getTitulo() + " | " + salaIdActual + " | " + fechaActual + " " + horaStr,
                "Nueva Sala:", comboSala,
                "Nueva Película:", comboPelicula,
                "Nueva Fecha (AAAA-MM-DD):", txtFecha,
                "Nueva Hora (0-23):", txtHora,
                "Nuevos Minutos (0-59):", txtMin
            };

            int opcion = JOptionPane.showConfirmDialog(this, formulario, "Modificar Función", JOptionPane.OK_CANCEL_OPTION);
            if (opcion == JOptionPane.OK_OPTION) {
                String nuevaSalaId = (String) comboSala.getSelectedItem();
                String nuevaPeliTit = (String) comboPelicula.getSelectedItem();
                String nuevaFecha = txtFecha.getText().trim();
                int nuevaHora = Integer.parseInt(txtHora.getText().trim());
                int nuevoMin = Integer.parseInt(txtMin.getText().trim());

                Sala nuevaSala = cineSeleccionado.obtenerSala(nuevaSalaId);
                Pelicula nuevaPeli = sistema.obtenerPelicula(nuevaPeliTit);
                Funcion nuevaF = new Funcion(nuevaFecha, nuevaHora, nuevoMin, nuevaPeli);

                // Quitar temporalmente la anterior, intentar programar la nueva y revertir si hay conflicto
                salaActual.cancelarFuncion(funcionActual);
                try {
                    nuevaSala.programarFuncion(nuevaF);
                    sistema.guardarCambios();
                    JOptionPane.showMessageDialog(this, "¡Función modificada con éxito!");
                    mostrarFunciones();
                } catch (ConflictoHorarioException ex) {
                    // Revertir para no perder la funcion original
                    salaActual.programarFuncion(funcionActual);
                    JOptionPane.showMessageDialog(this, "Conflicto de Horario: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (EntidadNoEncontradaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ==========================================
    // ELIMINAR CON VALIDACIÓN DE EXCEPCIONES
    // ==========================================

    private void ejecutarEliminar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Por favor selecciona un elemento de la tabla para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        switch (seccionActual) {
            case "CINES":
                String nombreCine = (String) modeloTabla.getValueAt(fila, 0);
                try {
                    sistema.eliminarCine(nombreCine); // throws EntidadNoEncontradaException
                    sistema.guardarCambios();
                    JOptionPane.showMessageDialog(this, "Cine '" + nombreCine + "' eliminado con éxito.");
                    if (cineSeleccionado != null && cineSeleccionado.getNombreCine().equalsIgnoreCase(nombreCine)) {
                        cineSeleccionado = null;
                        lblSubtitulo.setText("Cine activo: (Ninguno seleccionado)");
                        btnSalas.setEnabled(false);
                        btnPeliculas.setEnabled(false);
                        btnFunciones.setEnabled(false);
                    }
                    mostrarCines();
                } catch (EntidadNoEncontradaException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al Eliminar", JOptionPane.ERROR_MESSAGE);
                }
                break;

            case "SALAS":
                String idSala = (String) modeloTabla.getValueAt(fila, 0);
                try {
                    cineSeleccionado.eliminaSala(idSala); // throws EntidadNoEncontradaException
                    sistema.guardarCambios();
                    JOptionPane.showMessageDialog(this, "Sala '" + idSala + "' eliminada con éxito.");
                    mostrarSalas();
                } catch (EntidadNoEncontradaException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al Eliminar", JOptionPane.ERROR_MESSAGE);
                }
                break;

            case "PELICULAS":
                String titulo = (String) modeloTabla.getValueAt(fila, 0);
                try {
                    sistema.eliminarPelicula(titulo); // throws EntidadNoEncontradaException
                    sistema.guardarCambios();
                    JOptionPane.showMessageDialog(this, "Película '" + titulo + "' eliminada del catálogo.");
                    mostrarPeliculas();
                } catch (EntidadNoEncontradaException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al Eliminar", JOptionPane.ERROR_MESSAGE);
                }
                break;

            case "FUNCIONES":
                String salaId = (String) modeloTabla.getValueAt(fila, 0);
                String fechaF = (String) modeloTabla.getValueAt(fila, 2);
                String horaStr = (String) modeloTabla.getValueAt(fila, 3);
                int horaInt = Integer.parseInt(horaStr.split(":")[0]);

                try {
                    Sala s = cineSeleccionado.obtenerSala(salaId);
                    if (s.cancelarFuncion(fechaF, horaInt)) {
                        sistema.guardarCambios();
                        JOptionPane.showMessageDialog(this, "Función cancelada con éxito.");
                        mostrarFunciones();
                    } else {
                        JOptionPane.showMessageDialog(this, "No se pudo cancelar la función.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (EntidadNoEncontradaException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
        }
    }

    /**
     * Guarda los cambios en archivos de texto, cierra la ventana de administración
     * y vuelve a mostrar la ventana de inicio de sesión.
     */
    public void cerrarSesion() {
        sistema.guardarCambios();
        this.dispose(); // Cierra esta ventana
        if (this.ventanaLogin != null) {
            this.ventanaLogin.setVisible(true); // Vuelve a mostrar el Login
        }
    }
}
