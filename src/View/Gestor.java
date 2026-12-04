package View;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Panel principal del perfil Gestor, desde el cual puede instalar sensores,
 * desactivarlos, consultar el inventario, darse de baja o cerrar sesion de forma segura.
 */
public class Gestor extends JFrame {

    // CAMBIO: Botones declarados 'public' y sin metodos add...Listener() para repartir
    // su control entre SensorControl (sensores) y UsuarioControl (baja y logout).
    public JPanel contentPane;
    public JButton btnAnadirSensor;
    public JButton btnEliminarSensor;
    public JButton btnListarSensores;
    public JButton btnEliminarUsuario;
    public JButton btnSalir;

    /**
     * Constructor que inicializa la ventana del Gestor.
     */
    public Gestor() {
        setTitle("Panel del Gestor");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 460, 380);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Menu Principal - Gestor");
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(80, 25, 290, 25);
        contentPane.add(lblTitulo);

        btnAnadirSensor = new JButton("Instalar Nuevo Sensor");
        btnAnadirSensor.setBounds(120, 75, 210, 32);
        contentPane.add(btnAnadirSensor);

        btnEliminarSensor = new JButton("Desactivar Sensor");
        btnEliminarSensor.setBounds(120, 120, 210, 32);
        contentPane.add(btnEliminarSensor);

        btnListarSensores = new JButton("Ver Sensores Instalados");
        btnListarSensores.setBounds(120, 165, 210, 32);
        contentPane.add(btnListarSensores);

        btnEliminarUsuario = new JButton("Dar de baja mi cuenta");
        btnEliminarUsuario.setBounds(120, 225, 210, 30);
        contentPane.add(btnEliminarUsuario);

        btnSalir = new JButton("Salir (Logout)");
        btnSalir.setBounds(120, 270, 210, 32);
        contentPane.add(btnSalir);
    }
}