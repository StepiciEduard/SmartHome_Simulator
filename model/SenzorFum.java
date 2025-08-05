package model;

import java.util.Random;

public class SenzorFum {
    private boolean senzorActivat;
    private boolean senzorFumDetectat;

    public void activeaza() {
        senzorActivat = true;
    }

    public void dezactiveaza() {
        senzorActivat = false;
        senzorFumDetectat = false;
    }

    public boolean esteActiv() {
        return senzorActivat;
    }

    public boolean alertaFum() {
        return senzorFumDetectat;
    }

    public void detecteazaFum() {
        if (senzorActivat) {
            senzorFumDetectat = new Random().nextInt(10) == 0;
        }
    }
}
