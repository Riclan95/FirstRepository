package HomeWork_M4.Task1;

public class Deadlock {


    public static void main(String[] args) throws InterruptedException {

        Deadlock deadlock1 = new Deadlock();
        Deadlock deadlock2 = new Deadlock();

        Thread thread1 = new Thread(() -> {
            try {
                deadlock1.method1(deadlock2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread thread2 = new Thread(() -> {
            try {
                deadlock2.method1(deadlock1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        thread1.start();
        thread2.start();
        Thread.sleep(20);

        System.out.println(thread1.getState());
        System.out.println(thread2.getState());
    }



    public synchronized void method1(Deadlock deadLock) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " зашёл в метод 1");
        Thread.sleep(10);
        deadLock.method2(this);
    }

    public synchronized void method2(Deadlock deadLock) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " зашёл в метод 2");
        Thread.sleep(10);
        deadLock.method1(this);
    }
}


