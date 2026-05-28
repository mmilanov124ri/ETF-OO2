package Ziza_28_05.pcele;

public class Pcela extends Thread {
    private Kosnica kosnica;
    private static int nextId = 1;
    private int id = nextId ++;

    public Pcela(Kosnica kosnica){
        this.kosnica = kosnica;
    }

    @Override
    public void run() {
        try {
            while (!interrupted()) {
                kosnica.dodaj(id);
                int spavanje = (int) (100 + Math.random() * 100);
                Thread.sleep(spavanje);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
