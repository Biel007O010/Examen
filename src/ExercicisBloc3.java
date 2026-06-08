import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExercicisBloc3 extends JFrame {
    private JTextField nom;
    private JComboBox<String> volants;
    private JCheckBox controlTraccio;
    private JButton guardar;
    private JTextArea resultat;

    public ExercicisBloc3() {
        String[] volantes = {"Moza R3", "Fanatec CSL", "Logitech G29"};
        this.setTitle("Gui Simracing");
        this.setSize(500, 350);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        nom = new JTextField(15);
        volants = new JComboBox<>(volantes);
        controlTraccio = new JCheckBox("Control Traccio");
        resultat = new JTextArea(5, 20);
        resultat.setEditable(false);
        guardar = new JButton("Guardar");
        this.add(guardar);
        this.add(nom);
        this.add(volants);
        this.add(controlTraccio);
        this.add(resultat);
        this.setVisible(true);
        guardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String volante = volants.getSelectedItem().toString();
                String n = nom.getText();
                boolean ct = controlTraccio.isSelected();
                String resultCT;
                if (ct) {
                    resultCT = "Si";
                }
                else {
                    resultCT = "No";
                }
                if(n.isEmpty()) {
                    JOptionPane.showMessageDialog(ExercicisBloc3.this, "S'ha d'introduir un nom valid", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else {
                    resultat.append("Nom: " + n + " Volant: " + volante + " Control de Tracció: "  + resultCT + "\n");
                }
            }
        });

    }

    public static void main(String[] args) {
        ExercicisBloc3 frame = new ExercicisBloc3();
    }
}
