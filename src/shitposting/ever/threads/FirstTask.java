package shitposting.ever.threads;

public class FirstTask {
    public static void main(String[] args){
        //MyThread myThread = new MyThread();
        //myThread.start();
        //System.out.println("TEST");

        Thread thread = new Thread(new Runner());
        thread.start();
    }
}

class MyThread extends Thread{
    @Override
    public void run() {
        for (int i = 0; i<10; i++){
            System.out.println("I == " + i);
        }
    }
}
class Runner implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i<10; i++){
            System.out.println("I == " + i);
        }
    }
}