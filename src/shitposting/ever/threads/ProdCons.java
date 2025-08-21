package shitposting.ever.threads;

import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProdCons {
    private static BlockingQueue<Integer> bq = new ArrayBlockingQueue<>(10);
    public static void main(String[] args) throws InterruptedException {
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    produce();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    consumer();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        thread1.start();
        thread2.start();
        thread1.join();
        thread1.join();
    }
    private static void produce() throws InterruptedException {
        Random random = new Random();
        while (true){
            bq.put(random.nextInt(100));
        }
    }
    private static void consumer() throws InterruptedException {
        while (true){
            Thread.sleep(100);
            System.out.println(bq.take());
            System.out.println("queue size is: " + bq.size());
        }
    }
}
