package model;

public class Usa {
    private boolean deschisa;

    public void deschide(){
        if(!deschisa){
            deschisa = true;
        }
    }

    public void inchide(){
        if(deschisa){
            deschisa = false;
        }
    }

    public boolean esteDeschisa(){
        return deschisa;
    }

}
