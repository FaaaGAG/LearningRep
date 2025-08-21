package shitposting.ever.threads;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class SynchronizedByObject {
    public static void main(String[] args) throws InterruptedException {


        new Worker().main();
    }
}
class Worker{
    Object lock1 = new Object();
    Object lock2 = new Object();
    Random random = new Random();
    private List<Integer> list1 = new ArrayList<>();
    private List<Integer> list2 = new ArrayList<>();
    public void addToList1(){
        synchronized (lock1) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            list1.add(random.nextInt(100));
        }
    }
    public void addToList2(){
        synchronized (lock2) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            list2.add(random.nextInt(100));
        }
    }
    public void work(){
        for(int i = 0 ; i <1000; i++) {
            addToList1();
            addToList2();
        }
    }
    public void main() throws InterruptedException {
        long before = System.currentTimeMillis();
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                work();
            }
        });
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                work();
            }
        });

        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        long after = System.currentTimeMillis();
        System.out.println(after-before);

        System.out.println(list1.size());
        System.out.println(list2.size());
    }
}
