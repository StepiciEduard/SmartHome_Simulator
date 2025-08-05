package control;

import model.*;

public class SmartHomeControl {
    private Bec bec1;
    private Bec bec2;
    private Termostat termostat; 
    private SenzorFum senzorFum;
    private Usa usa;

    public SmartHomeControl() {
        this.bec1 = new Bec();
        this.bec2 = new Bec();
        this.termostat = new Termostat(15, 30); // Temperatura minima 18, maxima 25
        this.senzorFum = new SenzorFum();
        this.usa = new Usa();
    }
    public void pornesteBec1() {
        bec1.porneste();
    } 

    public void opresteBec1() {
        bec1.opreste();
    }

    public boolean esteBec1Activ() {
        return bec1.esteActiv();
    }

    public void seteazaTemperatura(int temperatura) {
        termostat.setTemperatura(temperatura);
    }

    public int getTemperatura() {
        return termostat.getTemperatura();
    }

    public int getTemperaturaMin() {
        return termostat.getTemperaturaMin();
    }

    public int getTemperaturaMax() {
        return termostat.getTemperaturaMax();
    }
    public boolean esteTermostatActiv() {
        return termostat.esteActiv();
    }

    public void pornesteSenzorFum() {
        senzorFum.activeaza();
    }

    public void detecteazaFumul() {
       senzorFum.detecteazaFum();
            if(senzorFum.alertaFum()) {
               bec2.porneste();
            }
            else {
                bec2.opreste();
            }
    }

    public boolean alertaFum() {
        return senzorFum.alertaFum();
    }

    public void deschideUsa() {
        usa.deschide();
    }
    public void inchideUsa() {
        usa.inchide();
    }
    public boolean esteUsaDeschisa() {
        return usa.esteDeschisa();
    }


}
