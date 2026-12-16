package anzeige;

import java.util.ArrayList;
import java.util.List;

public class Wertebasis {

    private int wert = 42;

    private List<Beobachter> beobachter =
            new ArrayList<>();

    public int getWert() {
        return wert;
    }

    public void setWert(int wert) {
        this.wert = wert;
        benachrichtigeBeobachter();
    }

    public void einsHoch() {
        setWert(wert + 1);
    }

    public void einsRunter() {
        setWert(wert - 1);
    }

    public void beobachterAnmelden(Beobachter b) {
        beobachter.add(b);
        b.aktualisieren(wert);
    }

    public void beobachterAbmelden(Beobachter b) {
        beobachter.remove(b);
    }

    private void benachrichtigeBeobachter() {
        for (Beobachter b : beobachter) {
            b.aktualisieren(wert);
        }
    }
}