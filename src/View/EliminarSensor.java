package View;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Vista utilizada por el Gestor para seleccionar y desactivar un sensor
 * instalado en la granja.
 */
public class EliminarSensor extends JFrame {

	// CAMBIO: Componentes publicos y eliminacion de metodos add...Listener().
	public JPanel contentPane;
	public JComboBox<String> comboBoxSensores;
	public JButton btnEliminar;
	public JButton btnVolver;

	/**
	 * Constructor que inicializa la ventana de desactivacion de sensores.
	 */
	public EliminarSensor() {
		setTitle("Desactivar Sensor");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 460, 250);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblSeleccion = new JLabel("Seleccione el sensor a desactivar:");
		lblSeleccion.setBounds(40, 35, 250, 25);
		contentPane.add(lblSeleccion);

		comboBoxSensores = new JComboBox<String>();
		comboBoxSensores.setBounds(40, 70, 365, 28);
		contentPane.add(comboBoxSensores);

		btnEliminar = new JButton("Desactivar");
		btnEliminar.setBounds(75, 135, 130, 32);
		contentPane.add(btnEliminar);

		btnVolver = new JButton("Volver");
		btnVolver.setBounds(240, 135, 130, 32);
		contentPane.add(btnVolver);
	}
}