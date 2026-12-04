package View;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Vista utilizada por el Gestor para dar de alta un nuevo sensor indicando su
 * tipo (segun el Real Decreto 692/2010) y sus coordenadas cartesianas (X, Y).
 */
public class IntroducirSensor extends JFrame {

    // CAMBIO: Atributos graficos declarados 'public' y eliminacion de metodos add...Listener()
    // para que SensorControl lea directamente comboBoxTipo, textFieldCoordX y textFieldCoordY.
    public JPanel contentPane;
    public JComboBox<String> comboBoxTipo;
    public JTextField textFieldCoordX;
    public JTextField textFieldCoordY;
    public JButton btnConfirmar;
    public JButton btnVolver;

    /**
     * Constructor que inicializa el formulario de instalacion de sensor.
     */
    public IntroducirSensor() {
        setTitle("Instalar Nuevo Sensor");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 450, 310);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTipo = new JLabel("Tipo de sensor:");
        lblTipo.setBounds(45, 40, 150, 25);
        contentPane.add(lblTipo);

        comboBoxTipo = new JComboBox<String>();
        comboBoxTipo.setModel(new DefaultComboBoxModel<String>(new String[] {
            "Temperatura exterior", "Temperatura interior", "Humedad", "NH3", "CO2"
        }));
        comboBoxTipo.setBounds(200, 40, 190, 25);
        contentPane.add(comboBoxTipo);

        JLabel lblCoordX = new JLabel("Coordenada X (0-150m):");
        lblCoordX.setBounds(45, 90, 150, 25);
        contentPane.add(lblCoordX);

        textFieldCoordX = new JTextField();
        textFieldCoordX.setBounds(200, 90, 190, 25);
        contentPane.add(textFieldCoordX);

        JLabel lblCoordY = new JLabel("Coordenada Y (0-15m):");
        lblCoordY.setBounds(45, 140, 150, 25);
        contentPane.add(lblCoordY);

        textFieldCoordY = new JTextField();
        textFieldCoordY.setBounds(200, 140, 190, 25);
        contentPane.add(textFieldCoordY);

        btnConfirmar = new JButton("Confirmar Instalacion");
        btnConfirmar.setBounds(55, 200, 175, 32);
        contentPane.add(btnConfirmar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(255, 200, 120, 32);
        contentPane.add(btnVolver);
    }
}