package ThreadTest;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Thread thread =  new Thread(){
            @Override
            public void run(){
                System.out.println("трэд работает");
                while(!Thread.currentThread().isInterrupted()){
                }
                System.out.println("Трэд завершил работу");
                try {
                    Thread.sleep(3);
                } catch (InterruptedException e) {
                }
                while(!Thread.currentThread().isInterrupted()){
                    System.out.println("хехе продолжаю работу");
                }
            }
        };

        thread.start();
        Thread.sleep(1);
        thread.interrupt();
        System.out.println(thread.isInterrupted());
        Thread.sleep(1);
        thread.interrupt();
    }
}
