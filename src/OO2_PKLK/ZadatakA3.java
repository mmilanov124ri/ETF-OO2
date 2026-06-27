package OO2_PKLK;

import java.util.concurrent.ThreadLocalRandom;

class Cekaonica {
    private int sledeciKlijent;

    public Cekaonica(){
    sledeciKlijent = 1;
    }

    public synchronized int uzmiSledecegKlijenta(){
        int klijent = sledeciKlijent;
        sledeciKlijent++;
        return klijent;
    }
}

class Salter extends Thread{
    private Cekaonica cekaonica;
    private int brojSaltera;

    public Salter(Cekaonica cekaonica, int brojSaltera){
        this.cekaonica = cekaonica;
        this.brojSaltera = brojSaltera;
    }

    @Override
    public void run(){
        while(!isInterrupted()){
            int klijent = cekaonica.uzmiSledecegKlijenta();

            System.out.println("Salter " + brojSaltera + " prima klijenta " + klijent);

            try{
                int vreme = ThreadLocalRandom.current().nextInt(400,1001);
                Thread.sleep(vreme);
            }catch (InterruptedException e){
                interrupt();
            }
        }
    }
}


public class ZadatakA3 {
    public static void main(String[] args) throws InterruptedException {
        Cekaonica cekaonica = new Cekaonica();

        Salter salter1 = new Salter(cekaonica, 1);
        Salter salter2 = new Salter(cekaonica, 2);
        Salter salter3 = new Salter(cekaonica, 3);

        salter1.start();
        salter2.start();
        salter3.start();

        Thread.sleep(5000);

        salter1.interrupt();
        salter2.interrupt();
        salter3.interrupt();

        salter1.join();
        salter2.join();
        salter3.join();

        System.out.println("Kraj");
    }
}
