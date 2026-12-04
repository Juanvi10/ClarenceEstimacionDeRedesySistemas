package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

/**
 * Vista que muestra al Operador la informacion y umbrales legales de lectura
 * establecidos por el Real Decreto 692/2010.
 */
public class InfoLecturas extends JFrame {

	// CAMBIO: Componentes publicos y eliminacion de metodos add...Listener() en la
	// vista.
	public JPanel contentPane;
	public JTextArea textAreaInfo;
	public JButton btnVolver;

	/**
	 * Constructor que inicializa la ventana de informacion de lecturas.
	 */
	public InfoLecturas() {
		setTitle("Informacion de Lecturas - RD 692/2010");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 480, 330);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTitulo = new JLabel("Parametros legales de referencia:");
		lblTitulo.setBounds(30, 20, 260, 25);
		contentPane.add(lblTitulo);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(30, 55, 405, 175);
		contentPane.add(scrollPane);

		textAreaInfo = new JTextArea();
		textAreaInfo.setEditable(false);
		textAreaInfo.setText(
				"- NH3: <= 20 ppm\n- CO2: <= 3000 ppm\n- Temp. Interior: <= Temp. Exterior + 3 C (si Ext > 30 C)\n- Humedad relativa media (48h): <= 70% (si Ext < 10 C)");
		scrollPane.setViewportView(textAreaInfo);

		btnVolver = new JButton("Volver");
		btnVolver.setBounds(175, 245, 120, 30);
		contentPane.add(btnVolver);
	}
}