package View;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

/**
 * Vista que presenta al Operador las alertas activas generadas por lecturas
 * fuera de los limites legales y permite acceder al reporte de mitigacion.
 */
public class ReporteAlerta extends JFrame {

    
    public JPanel contentPane;
    public JTextArea textAreaAlertas;
    public JButton btnMitigar;
    public JButton btnVolver;

    /**
     * Constructor que inicializa la pantalla de alertas.
     */
    public ReporteAlerta() {
        setTitle("Alertas de Sensores");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 460, 310);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Alertas registradas:");
        lblTitulo.setBounds(30, 20, 220, 25);
        contentPane.add(lblTitulo);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(30, 50, 385, 155);
        contentPane.add(scrollPane);

        textAreaAlertas = new JTextArea();
        textAreaAlertas.setEditable(false);
        scrollPane.setViewportView(textAreaAlertas);

        btnMitigar = new JButton("Reportar Mitigacion");
        btnMitigar.setBounds(55, 220, 175, 30);
        contentPane.add(btnMitigar);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(260, 220, 125, 30);
        contentPane.add(btnVolver);
    }
}