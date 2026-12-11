package HomeWork_M3.Strategy_Chain;

import HomeWork_M3.Strategy_Chain.Chain.OrderHandler;
import HomeWork_M3.Strategy_Chain.Chain.PaymentCheckHandler;
import HomeWork_M3.Strategy_Chain.Chain.StockCheckHandler;
import HomeWork_M3.Strategy_Chain.DiliveryStrategies.CourierDilivery;

public class Main {

    public static void main(String[] args) {
        Order order = new Order(new Product(1, "Table"), true, 10, new CourierDilivery());

        OrderHandler orderHandler = new StockCheckHandler();
        orderHandler.setNext(new PaymentCheckHandler());

        orderHandler.handle(order);
    }
}
