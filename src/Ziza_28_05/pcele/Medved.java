package Ziza_28_05.pcele;

public class Medved extends Thread {
    private Kosnica kosnica;

    public Medved(Kosnica kosnica){
        this.kosnica = kosnica;
    }

    @Override
    public void run() {
        try{
        while(!interrupted()){
            kosnica.pojedi();
        }
    }
        catch(InterruptedException e){

        }

    }
}
