package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Vista donde el Operador registra la accion de mitigacion ante una alerta
 * indicando el tiempo estimado de resolucion.
 */
public class ReporteMitigacion extends JFrame {

    // CAMBIO: Campos y botones declarados publicos; SensorControl gestiona sus eventos.
    public JPanel contentPane;
    public JTextField textFieldTiempo;
    public JTextField textFieldAccion;
    public JButton btnEnviar;
    public JButton btnVolver;

    /**
     * Constructor que inicializa el formulario de mitigacion de incidencias.
     */
    public ReporteMitigacion() {
        setTitle("Reporte de Mitigacion");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 450, 270);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblAccion = new JLabel("Accion a realizar:");
        lblAccion.setBounds(35, 40, 150, 25);
        contentPane.add(lblAccion);

        textFieldAccion = new JTextField();
        textFieldAccion.setBounds(195, 40, 200, 25);
        contentPane.add(textFieldAccion);

        JLabel lblTiempo = new JLabel("Tiempo estimado (min):");
        lblTiempo.setBounds(35, 90, 150, 25);
        contentPane.add(lblTiempo);

        textFieldTiempo = new JTextField();
        textFieldTiempo.setBounds(195, 90, 200, 25);
        contentPane.add(textFieldTiempo);

        btnEnviar = new JButton("Registrar Reporte");
        btnEnviar.setBounds(65, 160, 155, 30);
        contentPane.add(btnEnviar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(245, 160, 120, 30);
        contentPane.add(btnVolver);
    }
}