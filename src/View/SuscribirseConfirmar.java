package View;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Vista que permite al Operador seleccionar un sensor y confirmar su suscripcion
 * para monitorearlo.
 */
public class SuscribirseConfirmar extends JFrame {

    // CAMBIO: Visibilidad 'public' en los controles y sin listeners definidos en la vista.
    public JPanel contentPane;
    public JComboBox<String> comboBoxSensores;
    public JButton btnConfirmar;
    public JButton btnCancelar;

    /**
     * Constructor que inicializa la pantalla de confirmacion de suscripcion.
     */
    public SuscribirseConfirmar() {
        setTitle("Suscribirse a Sensor");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 450, 240);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblMensaje = new JLabel("Seleccione el sensor al que desea suscribirse:");
        lblMensaje.setBounds(35, 30, 340, 25);
        contentPane.add(lblMensaje);

        comboBoxSensores = new JComboBox<String>();
        comboBoxSensores.setBounds(35, 65, 365, 28);
        contentPane.add(comboBoxSensores);

        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setBounds(75, 130, 125, 30);
        contentPane.add(btnConfirmar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(235, 130, 125, 30);
        contentPane.add(btnCancelar);
    }
}