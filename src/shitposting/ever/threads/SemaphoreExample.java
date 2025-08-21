package shitposting.ever.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SemaphoreExample {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(100);
        Connection connection = Connection.getConnection();
        for(int i = 0; i<100;i++){
            executorService.submit(()->{
                try {
                    connection.work();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.DAYS);

    }
}
class Connection{
    private Semaphore semaphore = new Semaphore(10);
    private static Connection connection = new Connection();
    private int connectionCount;
    private Connection(){

    }
    public static Connection getConnection(){
        return connection;
    }
    public void work() throws InterruptedException {
        semaphore.acquire();
        try {
            doWork();
        } finally {
            semaphore.release();
        }
    }
    private void doWork() throws InterruptedException {
        synchronized (this){
            connectionCount++;
            System.out.println(connectionCount);
        }
        Thread.sleep(100);
        synchronized (this){
            connectionCount--;
        }
    }
}
