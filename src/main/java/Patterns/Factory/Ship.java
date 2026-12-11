package Patterns.Factory;

public class Ship implements  Transport {
    @Override
    public void runTransport() {
        System.out.println("Корабль плывёт");
    }
}
