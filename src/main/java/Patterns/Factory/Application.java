package Patterns.Factory;

public class Application {
    private TransportFactory transportFactory;

    public Application(TransportFactory transportFactory) {
        this.transportFactory = transportFactory;
    }

    public void run() {
        transportFactory.runTransport();
    }
}
