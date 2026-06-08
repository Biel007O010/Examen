import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExerciciLayouts extends JFrame {
    private JLabel configurcion;
    private JLabel direccionToken;
    private JLabel slippage;
    private JTextField text;
    private JPanel contentPane;
    private JPanel panellF1;
    private JPanel panellF2;
    private JComboBox<String> maxim;
    private JPanel panellBotons;
    JButton arrancar;
    JButton parar;

    public ExerciciLayouts() {
        String [] percentatge = {"1%", "5%", "10%", "25%", "50%"};
        this.setTitle("SNIPING BOT");
        this.setSize(450, 250);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        configurcion = new JLabel("Configuració del Bot");
        this.add(configurcion, BorderLayout.NORTH);
        configurcion.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane = new JPanel(); // 1. Nace la caja
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS)); // 2. Le ponemos el
        this.add(contentPane, BorderLayout.CENTER); // Aquí sí usamos BorderLayout porque 'this' es el JFrame

        panellF1 = new JPanel(new FlowLayout());
        panellF2 = new JPanel(new FlowLayout());
        direccionToken = new JLabel("Direccion del token:");
        text = new JTextField(25);
        slippage = new JLabel("Slippage:");
        maxim = new JComboBox<>(percentatge);

        panellF1.add(direccionToken);
        panellF1.add(text);
        panellF2.add(slippage);
        panellF2.add(maxim);

        contentPane.add(panellF1);
        contentPane.add(panellF2);

        panellBotons = new JPanel(new FlowLayout());
        arrancar = new JButton("Arrancar");
        parar = new JButton("Parar");
        panellBotons.add(arrancar);
        panellBotons.add(parar);
        this.add(panellBotons, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    public static void main(String[] args) {
        ExerciciLayouts frame = new ExerciciLayouts();
    }
}
