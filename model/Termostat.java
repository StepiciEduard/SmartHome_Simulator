package model;

public class Termostat {
    private int temperatura;
    private int temperaturaMin;
    private int temperaturaMax;

    public Termostat(int temperaturaMin, int temperaturaMax){
        this.temperaturaMin = temperaturaMin;
        this.temperaturaMax = temperaturaMax;
        this.temperatura = temperaturaMin; 
    }

    public void setTemperatura(int t){
        this.temperatura = t;
        if(temperatura < temperaturaMin){
            temperatura = temperaturaMin;
        } else if(temperatura > temperaturaMax){
            temperatura = temperaturaMax;
        }
    }

    public int getTemperatura(){
        return temperatura;
    }

    public int getTemperaturaMin(){
        return temperaturaMin;
    }

    public int getTemperaturaMax(){
        return temperaturaMax;
    }

    public boolean esteActiv(){
        return temperatura > temperaturaMin && temperatura < temperaturaMax;
    }
}
