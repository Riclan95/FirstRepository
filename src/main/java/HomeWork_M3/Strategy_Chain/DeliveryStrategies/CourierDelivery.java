package HomeWork_M3.Strategy_Chain.DeliveryStrategies;

public class CourierDelivery implements DeliveryStrategy {
    @Override
    public void dilivery() {
        System.out.println("Доставка курьером");
    }
}
