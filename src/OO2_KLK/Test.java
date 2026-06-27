package OO2_KLK;

public class Test extends Thread{
    public void run(){
        System.out.println("Test");
    }

    public synchronized void dodaj(){
        System.out.println("Dodaj");
    }

    public static void main(String[] args) throws InterruptedException {
        Test t = new Test();
        t.start();
        t.sleep(1000);
        t.join();
        System.out.println("Program");

    }
}
