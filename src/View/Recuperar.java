package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Vista dedicada a la recuperacion de credenciales mostrando la contrasena
 * asociada a un nombre de usuario registrado.
 */
public class Recuperar extends JFrame {

    // CAMBIO: Visibilidad 'public' en los controles y eliminacion de listeners en la Vista.
    public JPanel contentPane;
    public JTextField textFieldUsuario;
    public JLabel lblContrasenaRecuperada;
    public JButton btnBuscar;
    public JButton btnVolver;

    /**
     * Constructor que inicializa la pantalla de recuperacion de contrasena.
     */
    public Recuperar() {
        setTitle("Recuperar Contrasena");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 440, 280);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblUsuario = new JLabel("Introduce tu usuario:");
        lblUsuario.setBounds(45, 45, 150, 25);
        contentPane.add(lblUsuario);

        textFieldUsuario = new JTextField();
        textFieldUsuario.setBounds(200, 45, 175, 25);
        contentPane.add(textFieldUsuario);

        lblContrasenaRecuperada = new JLabel("");
        lblContrasenaRecuperada.setHorizontalAlignment(SwingConstants.CENTER);
        lblContrasenaRecuperada.setBounds(45, 95, 330, 25);
        contentPane.add(lblContrasenaRecuperada);

        btnBuscar = new JButton("Mostrar contrasena");
        btnBuscar.setBounds(65, 155, 160, 30);
        contentPane.add(btnBuscar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(250, 155, 110, 30);
        contentPane.add(btnVolver);
    }
}