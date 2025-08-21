package shitposting.ever.threads;

import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockExample {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();
        Run1 run1 = new Run1();
        Thread thread1 = new Thread(()->{
            run1.firsThread();
        });
        Thread thread2 = new Thread(()->{
            run1.secondThread();
        });
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        run1.finished();
        long end = System.currentTimeMillis();
        System.out.println("Time: " + (end-start));
    }
}
class Run1 {
    private Lock lock1 = new ReentrantLock();
    private Lock lock2 = new ReentrantLock();
    Random random = new Random();
    private Account account1 = new Account();
    private Account account2 = new Account();
    private void takeLock (Lock lock1, Lock lock2){
        boolean firstLockTaken = false;
        boolean secondLockTaken = false;
        while (true) {
            try {
                firstLockTaken = lock1.tryLock();
                secondLockTaken = lock2.tryLock();
            } finally {
                if (firstLockTaken && secondLockTaken) {
                    return;
                }
                if (firstLockTaken) {
                    lock1.unlock();
                }
                if (secondLockTaken) {
                    lock2.unlock();
                }
            }
        }

    }
    public void firsThread (){
        for(int i = 0; i<10000; i++){
            takeLock(lock1, lock2);
            try {
                Account.transfer(account1, account2, random.nextInt(100));
            } finally {
                lock1.unlock();
                lock2.unlock();
            }
        }
    }
    public void secondThread() {
        for (int i = 0; i < 10000; i++) {
            takeLock(lock2, lock1);
            try{
                Account.transfer(account2, account1, random.nextInt(100));
            } finally {
                lock1.unlock();
                lock2.unlock();
            }
        }
    }
    public void finished(){
        System.out.println(account1.getBalance());
        System.out.println(account2.getBalance());
        System.out.println("total balance " + (account1.getBalance()+account2.getBalance()));
    }
}
class Account {
    private int balance = 10000;
    public void deposite(int amount){
        balance+=amount;
    }
    public void withdraw(int amount){
        balance-=amount;
    }
    public int getBalance(){
        return balance;
    }
    public static void transfer(Account account1, Account account2, int amount){
        account1.withdraw(amount);
        account2.deposite(amount);
    }
}