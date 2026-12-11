package HomeWork_M3.Simple_Proxy;


public class Proxy implements ServiceInterface {
    private Service service;

    public Proxy(Service service) {
        this.service = service;
    }

    public boolean checkAccess(){
        System.out.println("Проверка доступа");
        return true;
    }

    @Override
    public void operation() {
        if (checkAccess()){
            System.out.println("Проверка пройдена, передаю задачу сервису");
            service.operation();
        }
    }
}
