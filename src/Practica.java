import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Practica extends JFrame {

    private JButton boto;
    private JLabel clicks;
    private int comptador = 0;

    public Practica() {
        this.setTitle("El meu comptador animat");
        this.setSize(300, 200);
        this.setLayout(new FlowLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.boto = new JButton("Clica'm");
        this.getContentPane().add(boto);
        clicks = new JLabel(String.valueOf(comptador));
        this.getContentPane().add(clicks);
        this.setVisible(true);

        boto.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                comptador++;
                clicks.setText(String.valueOf(comptador));
            }
        });

        boto.addMouseListener(new  MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                boto.setText("Va, clica'm!");
            }
            public void mouseExited(MouseEvent e) {
                boto.setText("Clica'm!");
            }
        });
    }
    void actualirzaJlabel(){
        clicks.setText(String.valueOf(comptador));
    }

    public static void main(String[] args) {
        Practica app = new Practica();
    }
}


