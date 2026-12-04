package View;

import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Vista emergente encargada de notificar al usuario cualquier error de validacion
 * o de operacion mediante un mensaje descriptivo.
 */
public class PantallaError extends JFrame {

    // CAMBIO: Etiqueta 'lblError' y boton 'btnOk' publicos; UsuarioControl controla el cierre.
    public JPanel contentPane;
    public JLabel lblError;
    public JButton btnOk;

    /**
     * Constructor que inicializa la pantalla de error.
     */
    public PantallaError() {
        setTitle("Error");
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setBounds(150, 150, 460, 210);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        lblError = new JLabel("Se ha producido un error.");
        lblError.setForeground(Color.RED);
        lblError.setHorizontalAlignment(SwingConstants.CENTER);
        lblError.setBounds(20, 40, 410, 35);
        contentPane.add(lblError);

        btnOk = new JButton("Aceptar");
        btnOk.setBounds(175, 105, 100, 30);
        contentPane.add(btnOk);
    }
}