package model;


public class Bec {
    public boolean becAprins;
    
    public void porneste(){
        becAprins = true;
    }

    public void opreste(){
        becAprins = false;
    }

    public boolean esteActiv(){
        return becAprins;
    }
}
