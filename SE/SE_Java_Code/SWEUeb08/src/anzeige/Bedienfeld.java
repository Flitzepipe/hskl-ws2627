package anzeige;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Bedienfeld {

    private Wertebasis wertebasis;

    public Bedienfeld(Wertebasis wertebasis) {
        this.wertebasis = wertebasis;
        createFrame();
    }

    // Wird beim Drücken von + aufgerufen
    private void verarbeitePlusAktion() {
        wertebasis.einsHoch();
    }

    // Wird beim Drücken von - aufgerufen
    private void verarbeiteMinusAktion() {
        wertebasis.einsRunter();
    }

    // Der folgende Code muss nicht verändert werden
    private static int letzteYPosition = 100;
    private static int controllerZaehler = 1;

    public void createFrame() {
        JFrame frame = new JFrame("Controller " + controllerZaehler);
        controllerZaehler++;

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setBounds(400, letzteYPosition, 250, 100);

        letzteYPosition += 100;

        frame.setLayout(null);

        JButton plus = new JButton("+");
        plus.setBounds(40, 18, 70, 25);
        plus.setFont(new Font("Arial", Font.PLAIN, 30));
        plus.addActionListener(e -> verarbeitePlusAktion());
        frame.add(plus);

        JButton minus = new JButton("-");
        minus.setBounds(130, 18, 70, 25);
        minus.setFont(new Font("Arial", Font.PLAIN, 30));
        minus.addActionListener(e -> verarbeiteMinusAktion());
        frame.add(minus);

        frame.setVisible(true);
    }
}