package Patterns.Factory;

public class Main {

    public static void main(String[] args) {
        TransportFactory ship = new ShipFactory();
        TransportFactory plane = new PlaneFactory();
        Application applicationShip = new Application(ship);
        Application applicationPlane = new Application(plane);

        applicationShip.run();
        applicationPlane.run();
    }
}
