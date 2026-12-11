package HomeWork_M3.Strategy_Chain.DiliveryStrategies;

public class MailDilivery implements DiliveryStrategy {
    @Override
    public void dilivery() {
        System.out.println("Отправка заказа почтой");
    }
}
