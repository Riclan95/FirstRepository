package HomeWork_M3.Strategy_Chain.DeliveryStrategies;

public class MailDelivery implements DeliveryStrategy {
    @Override
    public void dilivery() {
        System.out.println("Отправка заказа почтой");
    }
}
