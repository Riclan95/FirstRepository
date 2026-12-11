package HomeWork_M3.Strategy_Chain.DiliveryStrategies;

public class CourierDilivery implements DiliveryStrategy {
    @Override
    public void dilivery() {
        System.out.println("Доставка курьером");
    }
}
