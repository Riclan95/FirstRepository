package HomeWork_M3.Strategy_Chain.Chain;

import HomeWork_M3.Strategy_Chain.Order;
import HomeWork_M3.Strategy_Chain.Stock;

public class StockCheckHandler extends OrderHandler {
    @Override
    protected boolean canHandle(Order order) {
        return Stock.productExists(order.getProduct(),  order.getQuantity());
    }

    @Override
    protected void process(Order order) {
        System.out.println("Заказ зарезервирован");
    }

    @Override
    protected String getReason() {
        return "Товар отсутствует на складе в нужном количестве";
    }
}
