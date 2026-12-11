package HomeWork_M3.Simple_Proxy;

public class Service implements ServiceInterface {
    @Override
    public void operation() {
        System.out.println("Сервис приступил к выполнению задачи");
    }
}
