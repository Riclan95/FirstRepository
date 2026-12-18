package HomeWork_M3.Strategy_Chain;

import HomeWork_M3.Strategy_Chain.Chain.OrderHandler;
import HomeWork_M3.Strategy_Chain.Chain.PaymentCheckHandler;
import HomeWork_M3.Strategy_Chain.Chain.StockCheckHandler;
import HomeWork_M3.Strategy_Chain.DeliveryStrategies.CourierDelivery;

public class Main {

    public static void main(String[] args) {
        Order.OrderBuilder orderBuilder = new Order.OrderBuilder(new Product(1, "Table"));
        Order order = orderBuilder.paid(true).quantity(10).deliveryStrategy(new CourierDelivery()).build();

        OrderHandler orderHandler = new StockCheckHandler();
        orderHandler.setNext(new PaymentCheckHandler());

        orderHandler.handle(order);
    }
}
