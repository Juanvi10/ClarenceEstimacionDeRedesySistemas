package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Vista de confirmacion que informa al Gestor de que el nuevo sensor
 * se ha instalado correctamente en el sistema.
 */
public class SensorAnadido extends JFrame {

    // CAMBIO: Se elimina el metodo 'public void addOkListener(ActionListener listener)'
    // senalado expresamente por la profesora, y se expone 'btnOk' como publico para que
    // SensorControl le asigne el ActionListener directamente.
    public JPanel contentPane;
    public JLabel lblMensaje;
    public JButton btnOk;

    /**
     * Constructor que inicializa la ventana de confirmacion de sensor anadido.
     */
    public SensorAnadido() {
        setTitle("Sensor Instalado");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 420, 220);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        lblMensaje = new JLabel("Sensor instalado correctamente en la granja.");
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        lblMensaje.setBounds(25, 45, 360, 30);
        contentPane.add(lblMensaje);

        btnOk = new JButton("OK");
        btnOk.setBounds(155, 110, 100, 32);
        contentPane.add(btnOk);
    }
}