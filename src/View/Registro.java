package View;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Vista de registro de nuevos usuarios con seleccion de rol (Gestor u Operador)
 * y doble introduccion de contrasena para validacion.
 */
public class Registro extends JFrame {

    // CAMBIO: Componentes publicos y sin metodos add...Listener() para que UsuarioControl
    // enganche los eventos directamente sobre la instancia guardada en Singleton.
    public JPanel contentPane;
    public JTextField textFieldUsuario;
    public JPasswordField passwordField;
    public JPasswordField passwordFieldConfirmar;
    public JComboBox<String> comboBoxRol;
    public JButton btnRegistrar;
    public JButton btnVolver;

    /**
     * Constructor que inicializa la interfaz de Registro.
     */
    public Registro() {
        setTitle("Registro de Usuario");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 460, 350);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblUsuario = new JLabel("Login Name (max. 6):");
        lblUsuario.setBounds(40, 35, 165, 25);
        contentPane.add(lblUsuario);

        textFieldUsuario = new JTextField();
        textFieldUsuario.setBounds(215, 35, 180, 25);
        contentPane.add(textFieldUsuario);

        JLabel lblPass = new JLabel("Contrasena (max. 6):");
        lblPass.setBounds(40, 80, 165, 25);
        contentPane.add(lblPass);

        passwordField = new JPasswordField();
        passwordField.setBounds(215, 80, 180, 25);
        contentPane.add(passwordField);

        JLabel lblConfirmar = new JLabel("Confirmar contrasena:");
        lblConfirmar.setBounds(40, 125, 165, 25);
        contentPane.add(lblConfirmar);

        passwordFieldConfirmar = new JPasswordField();
        passwordFieldConfirmar.setBounds(215, 125, 180, 25);
        contentPane.add(passwordFieldConfirmar);

        JLabel lblRol = new JLabel("Rol:");
        lblRol.setBounds(40, 170, 165, 25);
        contentPane.add(lblRol);

        comboBoxRol = new JComboBox<String>();
        comboBoxRol.setModel(new DefaultComboBoxModel<String>(new String[] { "Operador", "Gestor" }));
        comboBoxRol.setBounds(215, 170, 180, 25);
        contentPane.add(comboBoxRol);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(85, 235, 120, 32);
        contentPane.add(btnRegistrar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(245, 235, 120, 32);
        contentPane.add(btnVolver);
    }
}