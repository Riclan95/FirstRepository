package HomeWork_M3.Strategy_Chain.Chain;

import HomeWork_M3.Strategy_Chain.Order;

public abstract class OrderHandler {
    private OrderHandler next;

    public void setNext(OrderHandler next) {
        this.next = next;
    }

    public void handle(Order order) {
        if (canHandle(order)) {
            process(order);
            if (next != null) {
                next.handle(order);
            }
        } else {
            System.out.println("Не удалось обработать заказ: " + getReason());
        }
    }

    protected abstract boolean canHandle(Order order);
    protected abstract void process(Order order);
    protected abstract String getReason();
}
