package View;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Panel principal del perfil Operador, desde el cual puede consultar sensores,
 * revisar lecturas, suscribirse o desvincularse de sensores, gestionar alertas,
 * darse de baja o cerrar sesion de forma segura.
 */
public class Operador extends JFrame {

	// CAMBIO: Botones declarados 'public' y sin metodos add...Listener() para que
	// SensorControl y UsuarioControl les enganchen los eventos directamente.
	public JPanel contentPane;
	public JButton btnVerSensores;
	public JButton btnInfoLecturas;
	public JButton btnSuscribirse;
	public JButton btnDesvincular;
	public JButton btnAlertas;
	public JButton btnEliminarUsuario;
	public JButton btnSalir;

	/**
	 * Constructor que inicializa la interfaz grafica del Operador.
	 */
	public Operador() {
		setTitle("Panel del Operador");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 480, 430);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTitulo = new JLabel("Menu Principal - Operador");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(90, 20, 290, 25);
		contentPane.add(lblTitulo);

		btnVerSensores = new JButton("Ver Sensores Activos");
		btnVerSensores.setBounds(125, 60, 220, 30);
		contentPane.add(btnVerSensores);

		btnInfoLecturas = new JButton("Informacion de Lecturas");
		btnInfoLecturas.setBounds(125, 102, 220, 30);
		contentPane.add(btnInfoLecturas);

		btnSuscribirse = new JButton("Suscribirse a Sensor");
		btnSuscribirse.setBounds(125, 144, 220, 30);
		contentPane.add(btnSuscribirse);

		btnDesvincular = new JButton("Desvincularse de Sensor");
		btnDesvincular.setBounds(125, 186, 220, 30);
		contentPane.add(btnDesvincular);

		btnAlertas = new JButton("Ver Alertas");
		btnAlertas.setBounds(125, 228, 220, 30);
		contentPane.add(btnAlertas);

		btnEliminarUsuario = new JButton("Dar de baja mi cuenta");
		btnEliminarUsuario.setBounds(125, 285, 220, 30);
		contentPane.add(btnEliminarUsuario);

		btnSalir = new JButton("Salir (Logout)");
		btnSalir.setBounds(125, 327, 220, 32);
		contentPane.add(btnSalir);
	}
}