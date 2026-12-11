package Patterns.Singleton;

import java.util.Set;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {
        int threadsCount = 100;
        ExecutorService executor = Executors.newFixedThreadPool(threadsCount);
        CountDownLatch startLatch = new CountDownLatch(1); // "стартовый пистолет"
        CountDownLatch endLatch = new CountDownLatch(threadsCount);
        Set<Integer> hashes = ConcurrentHashMap.newKeySet();

        for (int i = 0; i < threadsCount; i++) {
            executor.submit(() -> {
                try {
                    startLatch.await(); // все ждут сигнала
                    Singleton s = Singleton.getInstance();
                    hashes.add(System.identityHashCode(s));
                } catch (InterruptedException ignored) {}
                finally {
                    endLatch.countDown();
                }
            });
        }

        startLatch.countDown(); // СТАРТ! все ломанулись одновременно
        try {
            endLatch.await();       // ждем завершения всех
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        executor.shutdown();

        System.out.println("Создано конструктором: " + Singleton.constructorCalls);
        System.out.println("Разных объектов получено: " + hashes.size());

        if (Singleton.constructorCalls > 1 || hashes.size() > 1) {
            System.out.println("❌ СИНГЛТОН СЛОМАН (состояние гонки)");
        } else {
            System.out.println("✅ Синглтон потокобезопасен");
        }
    }


        /*Singleton s1;
        Singleton s2;

        Callable<Singleton> callable1 = () ->  Singleton.getInstance();
        FutureTask<Singleton> futureTask1 = new FutureTask<>(callable1);
        Thread thread1 = new Thread(futureTask1);
        thread1.start();

        Callable<Singleton> callable2 = () -> {return Singleton.getInstance();};
        FutureTask<Singleton> futureTask2 = new FutureTask<>(callable2);
        Thread thread2 = new Thread(futureTask2);
        thread2.start();

        try {
            s1 = futureTask1.get();
            s2 = futureTask2.get();

            System.out.println("s1: " + s1.hashCode());
            System.out.println("s2: " + s2.hashCode());
            System.out.println(s1 == s2);

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
*/
}
