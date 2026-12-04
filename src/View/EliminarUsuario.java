package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Vista de confirmacion para que el usuario autenticado revoque su acceso
 * y elimine definitivamente su cuenta del sistema.
 */
public class EliminarUsuario extends JFrame {

    // CAMBIO: Botones 'btnConfirmar' y 'btnCancelar' publicos sin listeners en la vista.
    public JPanel contentPane;
    public JButton btnConfirmar;
    public JButton btnCancelar;

    /**
     * Constructor que inicializa la ventana de confirmacion de baja de usuario.
     */
    public EliminarUsuario() {
        setTitle("Eliminar Cuenta de Usuario");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 430, 220);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblConfirmacion = new JLabel("Esta seguro de que desea eliminar su cuenta permanentemente?");
        lblConfirmacion.setHorizontalAlignment(SwingConstants.CENTER);
        lblConfirmacion.setBounds(20, 40, 380, 30);
        contentPane.add(lblConfirmacion);

        btnConfirmar = new JButton("Si, eliminar");
        btnConfirmar.setBounds(75, 105, 120, 32);
        contentPane.add(btnConfirmar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(225, 105, 120, 32);
        contentPane.add(btnCancelar);
    }
}