package HomeWork_M4.Task2;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    Lock lock = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {

        Main main = new Main();

        new Thread(main::printNumber, "1").start();
        Thread.sleep(10);
        new Thread(main::printNumber, "2").start();
    }

    public void printNumber() {
        while (true) {
            lock.lock();
            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName());
            lock.unlock();
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

