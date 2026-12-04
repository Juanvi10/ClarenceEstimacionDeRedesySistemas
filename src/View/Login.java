package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Vista de inicio de sesion (Login) donde el usuario introduce su loginName y
 * contrasena para autenticarse en el sistema.
 */
public class Login extends JFrame {

	// CAMBIO: Atributos graficos declarados como 'public' y eliminados todos los
	// metodos
	// add...Listener() que acoplaban eventos dentro de la Vista.
	public JPanel contentPane;
	public JTextField textFieldUsuario;
	public JPasswordField passwordField;
	public JButton btnContinuar;
	public JButton btnRecuperar;
	public JButton btnVolver;

	/**
	 * Constructor que inicializa la interfaz grafica de Login.
	 */
	public Login() {
		setTitle("Login - MiGranjaAvicola");
		// CAMBIO: DO_NOTHING_ON_CLOSE en ventanas secundarias para forzar navegacion
		// controlada.
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 450, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblUsuario = new JLabel("Nombre de usuario:");
		lblUsuario.setBounds(45, 50, 140, 25);
		contentPane.add(lblUsuario);

		textFieldUsuario = new JTextField();
		textFieldUsuario.setBounds(195, 50, 180, 25);
		contentPane.add(textFieldUsuario);

		JLabel lblContrasena = new JLabel("Contrasena:");
		lblContrasena.setBounds(45, 100, 140, 25);
		contentPane.add(lblContrasena);

		passwordField = new JPasswordField();
		passwordField.setBounds(195, 100, 180, 25);
		contentPane.add(passwordField);

		btnContinuar = new JButton("Continuar");
		btnContinuar.setBounds(150, 155, 130, 30);
		contentPane.add(btnContinuar);

		btnRecuperar = new JButton("Recuperar contrasena");
		btnRecuperar.setBounds(45, 215, 175, 28);
		contentPane.add(btnRecuperar);

		btnVolver = new JButton("Volver");
		btnVolver.setBounds(255, 215, 120, 28);
		contentPane.add(btnVolver);
	}
}