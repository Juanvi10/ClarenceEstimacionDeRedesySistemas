package View;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Vista de confirmacion para que el Operador se desvincule del monitoreo
 * de un sensor asignado previamente.
 */
public class DesvincularSeguro extends JFrame {

    // CAMBIO: Componentes publicos y eliminacion de metodos add...Listener().
    public JPanel contentPane;
    public JComboBox<String> comboBoxSuscritos;
    public JButton btnConfirmar;
    public JButton btnCancelar;

    /**
     * Constructor que inicializa la ventana de desvinculacion de sensor.
     */
    public DesvincularSeguro() {
        setTitle("Desvincularse de Sensor");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 450, 240);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblPregunta = new JLabel("Seguro que desea desvincularse del sensor?");
        lblPregunta.setBounds(35, 30, 340, 25);
        contentPane.add(lblPregunta);

        comboBoxSuscritos = new JComboBox<String>();
        comboBoxSuscritos.setBounds(35, 65, 365, 28);
        contentPane.add(comboBoxSuscritos);

        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setBounds(75, 130, 125, 30);
        contentPane.add(btnConfirmar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(235, 130, 125, 30);
        contentPane.add(btnCancelar);
    }
}