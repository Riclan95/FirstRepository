package HomeWork_M3.Strategy_Chain.Chain;

import HomeWork_M3.Strategy_Chain.Order;
import HomeWork_M3.Strategy_Chain.Stock;

public class PaymentCheckHandler extends OrderHandler {
    @Override
    protected boolean canHandle(Order order) {
        return order.isPaid();
    }

    @Override
    protected void process(Order order) {
        Stock.getProduct(order.getProduct(), order.getQuantity());
        System.out.println("Заказ оплачен");
        order.getDiliveryStrategy().dilivery();
    }

    @Override
    protected String getReason() {
        return "Заказ не оплачен";
    }
}
