package shitposting.ever.threads;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(2);
        new Thread(() -> {
            countDownLatch.countDown();
            System.out.println("FirstThreadIsWorking");
        }).start();
        new Thread(()->{
            countDownLatch.countDown();
            System.out.println("SecondThreadIsWorking");
        }).start();
        countDownLatch.await();
        System.out.println("AllThreadIsDone");
    }
}