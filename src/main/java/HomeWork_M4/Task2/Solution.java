package HomeWork_M4.Task2;

import java.util.concurrent.atomic.AtomicInteger;

public class Solution {

    private static final AtomicInteger atomicInteger = new AtomicInteger(1);

    public static void main(String[] args) throws InterruptedException {

        Solution solution = new Solution();

        new Thread(() -> solution.printNumber(1), "1").start();
        new Thread(() -> solution.printNumber(2), "2").start();
    }

    public synchronized void printNumber(int number){
        while (true){
            try {
                while (number != atomicInteger.get()){
                    wait();
                }
                System.out.println(number);
                atomicInteger.set(number == 1 ? 2 : 1);
                notifyAll();
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}