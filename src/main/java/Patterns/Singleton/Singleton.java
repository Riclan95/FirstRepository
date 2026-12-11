package Patterns.Singleton;

public class Singleton {

    private static volatile Singleton instance;
    public static int constructorCalls = 0;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
