package Ziza_14_05;


import java.util.Scanner;

class Counter extends Thread{
    public void m(){

    }

    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
            if(Thread.interrupted()){
                break;
            }
            System.out.println("Counter:" + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Thread finished");
    }


}


public class Cas {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello");
        Counter c = new Counter();
        c.start();

        Thread.sleep(4000);
        c.interrupt();
        c.join();

        System.out.println("Program finished");
    }


}
