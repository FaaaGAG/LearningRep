package shitposting.ever.threads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lesson5 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2); // создать потоки
        for(int i = 0;i<5;i++){
            executorService.submit(new Work(i)); //передать объект для выполнения
        }
        executorService.shutdown(); //остановить потоки
        System.out.println("all task submitted");
        executorService.awaitTermination(1, TimeUnit.DAYS);//завершить выполнение если прошло определенное время
    }
}
class Work implements Runnable{
    private int id;

    public Work(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("hello" + id);
    }
}