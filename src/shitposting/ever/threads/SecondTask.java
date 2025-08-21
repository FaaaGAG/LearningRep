package shitposting.ever.threads;

import java.util.Scanner;

public class SecondTask {
    public static void main(String[] args) {
        MyThread1 thread = new MyThread1();
        thread.start();
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
        thread.shutdown();
    }
}
class MyThread1 extends Thread{
    private volatile boolean running = true;
    @Override
    public void run() {
        while (running){
            System.out.println("HI NIGGA");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public void shutdown(){
        this.running = false;
    }
}