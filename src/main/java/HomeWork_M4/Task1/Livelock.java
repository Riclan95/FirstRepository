package HomeWork_M4.Task1;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Livelock {

    Lock lock1 = new ReentrantLock(true);
    Lock lock2 = new ReentrantLock(true);

    public static void main(String[] args) throws InterruptedException {
        Livelock livelock = new Livelock();
        new Thread(livelock::method1, "Первый").start();
        new Thread(livelock::method2, "Второй").start();
    }


    public void method1(){
        while(true){
            lock1.tryLock();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + " Захватил lock1, пытаюсь захватить lock2");
            if(lock2.tryLock()){
                System.out.println(Thread.currentThread().getName() + " Успешно захватил lock2");
            } else {
                System.out.println(Thread.currentThread().getName() + " не удалось захватить lock2");
                System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getState());
                lock1.unlock();
                continue;
            }

            System.out.println(Thread.currentThread().getName() + " Завершаю работу");
            lock1.unlock();
            lock2.unlock();
            break;
        }
    }

    public void method2(){
        while(true){
            lock2.tryLock();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + " Захватил lock2, пытаюсь захватить lock1");
            if(lock1.tryLock()){
                System.out.println(Thread.currentThread().getName() + " Успешно захватил lock1");
            } else {
                System.out.println(Thread.currentThread().getName() + " не удалось захватить lock1");
                System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getState());
                lock2.unlock();
                continue;
            }

            System.out.println(Thread.currentThread().getName() + " Завершаю работу");
            lock2.unlock();
            lock1.unlock();
            break;
        }
    }

}
