package Patterns.Factory;

public class Plane implements Transport {
    @Override
    public void runTransport() {
        System.out.println("Самолёт летит");
    }
}
