package HomeWork_M3.Strategy_Chain.DiliveryStrategies;

public class PickUp implements DiliveryStrategy {

    @Override
    public void dilivery() {
        System.out.println("Самовывоз заказа");
    }
}
