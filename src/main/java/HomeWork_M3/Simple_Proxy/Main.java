package HomeWork_M3.Simple_Proxy;

public class Main {

    public static void main(String[] args) {
        ServiceInterface service = new Proxy(new Service());
        service.operation();
    }
}
