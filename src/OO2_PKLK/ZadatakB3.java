package OO2_PKLK;

import java.util.concurrent.ThreadLocalRandom;

class Magacint{
    private String[] faze = {"pack", "process", "labe", "ship"};
    private int trenutnaFaza = 0;

    public synchronized String dohvatiSledecuFazu(){
        String faza = faze[trenutnaFaza];

        trenutnaFaza = (trenutnaFaza + 1) % faze.length;

        return faza;
    }
}

class Radnik extends Thread{
    private String ime;
    private Magacint magacin;

    public Radnik(String ime, Magacint magacin){
        this.ime = ime;
        this.magacin = magacin;
    }

    @Override
    public void run(){
        while(!isInterrupted()){
            String faza = magacin.dohvatiSledecuFazu();

            System.out.println(ime + " radi " + faza);

            try{
                int vreme = ThreadLocalRandom.current().nextInt(350,1001);
                Thread.sleep(vreme);
            }catch (InterruptedException e){
                interrupt();
            }
        }
    }
}




public class ZadatakB3 {
    public static void main(String[] args) throws InterruptedException {
        Magacint magacin = new Magacint();

        Radnik r1 = new Radnik("Radnik1", magacin);
        Radnik r2 = new Radnik("Radnik2", magacin);

        r1.start();
        r2.start();

        Thread.sleep(5000);

        r1.interrupt();
        r2.interrupt();

        r1.join();
        r2.join();

        System.out.println("Kraj");

    }
}
