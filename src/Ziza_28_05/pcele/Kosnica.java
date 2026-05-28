package Ziza_28_05.pcele;

import java.util.ArrayList;
import java.util.List;

public class Kosnica {
    private int kap;
    private int med = 0;

    public Kosnica(int kap){
        this.kap = kap;
    }

    public synchronized void dodaj(int id) throws InterruptedException{
        while(med == kap) this.wait(); //WHILE UMESTO IF DA BI SE PROVERIO USLOV
            med++;
            this.notifyAll();
    }

    public synchronized void pojedi() throws InterruptedException{
        while(med < kap) this.wait();
            med = 0;
            System.out.println("Medved je pojeo sve");
            this.notifyAll();
    }

    public static void main(String[] args) throws InterruptedException{
        Kosnica kosnica = new Kosnica(5);
        Medved medved = new Medved(kosnica);
        medved.start();
        List<Pcela> pcele = new ArrayList<Pcela>();

        for(int i = 0;i<10;i++){
            Pcela p = new Pcela(kosnica);
            p.start();
            pcele.add(p);
        }

        Thread.sleep(5000);

        medved.interrupt();
        medved.join();
        for(int i = 0;i<10;i++){
            Pcela p = pcele.get(i);
            p.interrupt();
            p.join();
        }
        System.out.println("Kraj");
    }
}
