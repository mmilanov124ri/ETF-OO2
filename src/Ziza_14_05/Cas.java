package Ziza_14_05;



class Counter extends Thread{
    public void m(){

    }

    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
            System.out.println("Counter:" + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


}


public class Cas {
    public static void main(String[] args){
        Counter c = new Counter();
        c.start();
        System.out.println("Hello");
    }


}
