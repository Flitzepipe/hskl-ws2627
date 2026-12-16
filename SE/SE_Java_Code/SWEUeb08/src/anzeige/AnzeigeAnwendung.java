package anzeige;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

public class AnzeigeAnwendung {

    private static Anzeige a2;
    private static Anzeige a4;

    private static boolean a2Entfernt = false;
    private static boolean a4Hinzugefuegt = false;
    private static boolean a2WiederAktiv = false;

    public static void main(String[] args) {

        Wertebasis wb = new Wertebasis();

        Anzeige a1 = new Anzeige();
        a2 = new Anzeige();
        Anzeige a3 = new Anzeige();

        wb.beobachterAnmelden(a1);
        wb.beobachterAnmelden(a2);
        wb.beobachterAnmelden(a3);

        // MVC (Aufgabe d)
        new Bedienfeld(wb);
        new Bedienfeld(wb);

        // Beobachter-Aufgabe (Aufgabe c)
        zaehleWertebasisHoch(wb);
    }

    public static void zaehleWertebasisHoch(Wertebasis wb) {

        javax.swing.SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                Timer timer = new Timer(1000, new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        wb.einsHoch();

                        // Bei 50 Anzeige entfernen
                        if (wb.getWert() >= 50 && !a2Entfernt) {
                            wb.beobachterAbmelden(a2);
                            a2Entfernt = true;
                        }

                        // Bei 60 neue Anzeige hinzufügen
                        if (wb.getWert() >= 60 && !a4Hinzugefuegt) {
                            a4 = new Anzeige();
                            wb.