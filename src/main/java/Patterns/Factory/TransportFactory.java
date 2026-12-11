package Patterns.Factory;

public interface TransportFactory {

    Transport createTransport();

    default void runTransport() {
        Transport transport = createTransport();
        transport.runTransport();
    }
}
