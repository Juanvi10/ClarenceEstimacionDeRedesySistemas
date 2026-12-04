package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

/**
 * Vista que muestra el listado de todos los sensores activos instalados
 * actualmente en la granja.
 */
public class ListaSensores extends JFrame {

    // CAMBIO: Atributos 'listSensores' y 'btnVolver' declarados publicos sin metodos add...Listener().
    public JPanel contentPane;
    public JList<String> listSensores;
    public JButton btnVolver;

    /**
     * Constructor que inicializa la pantalla de listado de sensores.
     */
    public ListaSensores() {
        setTitle("Inventario de Sensores Activos");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 480, 340);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Sensores activos en la granja:");
        lblTitulo.setBounds(35, 20, 250, 25);
        contentPane.add(lblTitulo);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(35, 55, 395, 180);
        contentPane.add(scrollPane);

        listSensores = new JList<String>();
        scrollPane.setViewportView(listSensores);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(175, 250, 120, 32);
        contentPane.add(btnVolver);
    }
}