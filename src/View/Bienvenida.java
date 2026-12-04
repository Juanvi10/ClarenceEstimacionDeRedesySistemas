package View;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Vista inicial de la aplicacion MiGranjaAvicola que permite elegir entre
 * iniciar sesion (Login) o registrar un nuevo usuario (Registro).
 */
public class Bienvenida extends JFrame {

	// CAMBIO: Los componentes interactivos se declaran 'public' y se eliminan los
	// metodos
	// addLoginListener / addRegistroListener para que UsuarioControl los gestione
	// directamente.
	public JPanel contentPane;
	public JButton btnRegistro;
	public JButton btnLogin;

	/**
	 * Constructor que inicializa los componentes graficos de la pantalla de
	 * Bienvenida.
	 */
	public Bienvenida() {
		setTitle("Bienvenida - MiGranjaAvicola");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 320);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTitulo = new JLabel("Bienvenido a Mi Granja Avicola");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(50, 35, 340, 30);
		contentPane.add(lblTitulo);

		btnRegistro = new JButton("Registro");
		btnRegistro.setBounds(145, 105, 140, 35);
		contentPane.add(btnRegistro);

		btnLogin = new JButton("Login");
		btnLogin.setBounds(145, 165, 140, 35);
		contentPane.add(btnLogin);
	}
}