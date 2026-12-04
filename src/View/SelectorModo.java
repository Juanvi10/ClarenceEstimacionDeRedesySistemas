package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Vista auxiliar de seleccion de modo de trabajo (Gestor u Operador).
 */
public class SelectorModo extends JFrame {

    // CAMBIO: Botones declarados publicos sin metodos add...Listener().
    public JPanel contentPane;
    public JButton btnGestor;
    public JButton btnOperador;
    public JButton btnVolver;

    /**
     * Constructor que inicializa la pantalla de seleccion de modo.
     */
    public SelectorModo() {
        setTitle("Seleccionar Modo");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 420, 270);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Seleccione el perfil de acceso:");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(60, 30, 290, 25);
        contentPane.add(lblTitulo);

        btnGestor = new JButton("Modo Gestor");
        btnGestor.setBounds(125, 75, 160, 30);
        contentPane.add(btnGestor);

        btnOperador = new JButton("Modo Operador");
        btnOperador.setBounds(125, 120, 160, 30);
        contentPane.add(btnOperador);

        btnVolver = new JButton("Cerrar Sesion");
        btnVolver.setBounds(125, 175, 160, 30);
        contentPane.add(btnVolver);
    }
}