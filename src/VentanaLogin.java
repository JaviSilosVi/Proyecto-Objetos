import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Ventana inicial de inicio de sesion para administradores y acceso de clientes.
 *
 * @author Pablo de Jesús Salazar Rioú y Javier Silos Villegas
 * @version 2.0
 */
public class VentanaLogin extends JFrame {
    private Sistema sistema;

    /**
     * Constructor de la ventana de Login. Construye la interfaz de acceso para administradores y clientes.
     *
     * @param sistema Instancia principal del sistema de cines.
     */
    public VentanaLogin(Sistema sistema) {
        this.sistema = sistema;

        // Configuración básica de la ventana
        this.setTitle("Sistema Cine - Login");
        this.setSize(600, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // Centrar en la pantalla
        this.setLayout(null); // Posicionamiento simple por coordenadas 
        this.getContentPane().setBackground(new Color(10, 15, 35)); // Fondo oscuro 

        // Encabezado
        JPanel panelHeader = new JPanel();
        panelHeader.setBounds(0, 0, 600, 50);
        panelHeader.setBackground(new Color(15, 30, 60));
        panelHeader.setLayout(null);

        JLabel lblTitulo = new JLabel("Sistema Cine - Login");
        lblTitulo.setBounds(20, 12, 200, 25);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        panelHeader.add(lblTitulo);
        this.add(panelHeader);

        // Subtítulo
        JLabel lblPregunta = new JLabel("¿Quién nos visita el día de hoy?", SwingConstants.CENTER);
        lblPregunta.setBounds(50, 70, 500, 30);
        lblPregunta.setForeground(Color.WHITE);
        lblPregunta.setFont(new Font("Arial", Font.BOLD, 15));
        this.add(lblPregunta);

        // Botón Administrador
        JButton btnAdmin = new JButton("Administrador");
        btnAdmin.setBounds(200, 120, 200, 35);
        btnAdmin.setBackground(new Color(200, 210, 225));
        btnAdmin.setFont(new Font("Arial", Font.BOLD, 13));
        this.add(btnAdmin);

        // Botón Cliente
        JButton btnCliente = new JButton("Cliente");
        btnCliente.setBounds(200, 170, 200, 35);
        btnCliente.setBackground(new Color(180, 195, 215));
        btnCliente.setFont(new Font("Arial", Font.BOLD, 13));
        this.add(btnCliente);

        // Selector rápido de Administradores registrados
        JLabel lblAdmins = new JLabel("Admins");
        lblAdmins.setBounds(160, 212, 60, 25);
        lblAdmins.setForeground(new Color(180, 220, 255));
        lblAdmins.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(lblAdmins);

        JComboBox<String> comboAdmins = new JComboBox<>();
        comboAdmins.addItem("-- Seleccionar --");
        for (Administrador a : sistema.getAdministradores().values()) {
            comboAdmins.addItem(a.getNombre());
        }
        comboAdmins.setBounds(230, 212, 170, 24);
        comboAdmins.setFont(new Font("Arial", Font.PLAIN, 12));
        this.add(comboAdmins);

        // Campo Usuario
        JLabel lblUser = new JLabel("Usuario");
        lblUser.setBounds(160, 246, 60, 25);
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(lblUser);

        JTextField txtUsuario = new JTextField();
        txtUsuario.setBounds(230, 246, 170, 25);
        txtUsuario.setBackground(new Color(20, 25, 50));
        txtUsuario.setForeground(Color.WHITE);
        txtUsuario.setCaretColor(Color.WHITE);
        this.add(txtUsuario);

        // Campo PIN
        JLabel lblPin = new JLabel("PIN");
        lblPin.setBounds(160, 280, 60, 25);
        lblPin.setForeground(Color.WHITE);
        lblPin.setFont(new Font("Arial", Font.BOLD, 12));
        this.add(lblPin);

        JPasswordField txtPin = new JPasswordField();
        txtPin.setBounds(230, 280, 170, 25);
        txtPin.setBackground(new Color(20, 25, 50));
        txtPin.setForeground(Color.WHITE);
        txtPin.setCaretColor(Color.WHITE);
        this.add(txtPin);

        // Botón Ingresar
        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(240, 320, 150, 35);
        btnIngresar.setBackground(new Color(30, 100, 220));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 13));
        this.add(btnIngresar);

        // Al seleccionar del menú desplegable, llenar campo usuario
        comboAdmins.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String seleccionado = (String) comboAdmins.getSelectedItem();
                if (seleccionado != null && !seleccionado.equals("-- Seleccionar --")) {
                    txtUsuario.setText(seleccionado);
                    txtPin.requestFocus();
                }
            }
        });

        // Botón Registrar Admin (esquina inferior derecha)
        JButton btnRegistrarAdmin = new JButton("+ Nuevo Admin");
        btnRegistrarAdmin.setBounds(430, 365, 130, 28);
        btnRegistrarAdmin.setBackground(new Color(35, 65, 90));
        btnRegistrarAdmin.setForeground(Color.WHITE);
        btnRegistrarAdmin.setFont(new Font("Arial", Font.BOLD, 11));
        this.add(btnRegistrarAdmin);

        // Acción: Botón Cliente
        btnCliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanaCliente();
            }
        });

        // Acción: Botón Administrador o Botón Ingresar
        ActionListener accionLoginAdmin = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = txtUsuario.getText().trim();
                String pin = new String(txtPin.getPassword()).trim();

                // Si están vacíos, pedir mediante diálogos rápidos
                if (usuario.isEmpty()) {
                    usuario = JOptionPane.showInputDialog(VentanaLogin.this, "Ingresa tu nombre de Administrador (ej. Pablo o Admin):");
                    if (usuario == null || usuario.trim().isEmpty()) return;
                    usuario = usuario.trim();
                }

                if (pin.isEmpty()) {
                    pin = JOptionPane.showInputDialog(VentanaLogin.this, "Ingresa tu PIN de acceso:");
                    if (pin == null || pin.trim().isEmpty()) return;
                    pin = pin.trim();
                }

                Administrador admin = sistema.autenticarAdmin(usuario, pin);
                if (admin != null) {
                    JOptionPane.showMessageDialog(VentanaLogin.this, 
                        "¡Bienvenido al panel, Administrador " + admin.getNombre() + "!", 
                        "Acceso Concedido", 
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    VentanaAdmin ventanaAdmin = new VentanaAdmin(sistema, admin, VentanaLogin.this);
                    ventanaAdmin.setVisible(true);
                    VentanaLogin.this.setVisible(false);
                    txtPin.setText("");
                } else {
                    JOptionPane.showMessageDialog(VentanaLogin.this, 
                        "Credenciales incorrectas.\nVerifica que el nombre de usuario y el PIN sean correctos.", 
                        "Error de Acceso", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };

        btnAdmin.addActionListener(accionLoginAdmin);
        btnIngresar.addActionListener(accionLoginAdmin);

        // Acción: Registrar nuevo Administrador
        btnRegistrarAdmin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nuevoNombre = JOptionPane.showInputDialog(VentanaLogin.this, "Ingresa el nombre del nuevo Administrador:");
                if (nuevoNombre == null) return;
                if (nuevoNombre.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaLogin.this, "El nombre del administrador no puede estar vacío.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String nuevoPin = JOptionPane.showInputDialog(VentanaLogin.this, "Crea un PIN secreto (exactamente 4 dígitos numéricos):");
                if (nuevoPin == null) return;
                if (nuevoPin.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaLogin.this, "El PIN no puede estar vacío.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    if (sistema.getAdministradores().containsKey(nuevoNombre.trim().toLowerCase())) {
                        throw new IllegalArgumentException("Ya existe un administrador registrado con el nombre '" + nuevoNombre.trim() + "'.");
                    }
                    Administrador.validarFormatoPin(nuevoPin.trim());
                    Administrador nuevoAdmin = new Administrador(nuevoNombre.trim(), nuevoPin.trim());
                    sistema.registrarAdministrador(nuevoAdmin);
                    sistema.guardarCambios();
                    comboAdmins.addItem(nuevoAdmin.getNombre());
                    comboAdmins.setSelectedItem(nuevoAdmin.getNombre());
                    JOptionPane.showMessageDialog(VentanaLogin.this, 
                        "¡Administrador '" + nuevoNombre.trim() + "' registrado con éxito!\nYa puedes iniciar sesión con tu PIN.", 
                        "Registro Exitoso", 
                        JOptionPane.INFORMATION_MESSAGE);
                    txtUsuario.setText(nuevoNombre.trim());
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(VentanaLogin.this, 
                        "Error en el formato: " + ex.getMessage(), 
                        "Error de Validación", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                sistema.guardarCambios();
            }
        });
    }

    /**
     * Solicita el nombre del cliente y abre la ventana de cartelera interactiva.
     */
    public void abrirVentanaCliente() {
        String nombre = JOptionPane.showInputDialog(this, "Ingresa tu nombre para ver tus boletos y cartelera:", "Acceso de Cliente", JOptionPane.QUESTION_MESSAGE);
        if (nombre == null) {
            return; // Canceló
        }
        if (nombre.trim().isEmpty()) {
            nombre = "Invitado";
        }
        Cliente cliente = new Cliente(nombre.trim());
        VentanaCliente ventanaCliente = new VentanaCliente(this.sistema, cliente, this);
        ventanaCliente.setVisible(true);
        this.setVisible(false); // Ocultar la ventana de Login
    }
}
