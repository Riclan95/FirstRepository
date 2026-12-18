package HomeWork_M3.Strategy_Chain.DeliveryStrategies;

public class PickUp implements DeliveryStrategy {

    @Override
    public void dilivery() {
        System.out.println("Самовывоз заказа");
    }
}
