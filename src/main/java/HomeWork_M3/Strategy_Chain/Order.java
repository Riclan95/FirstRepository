package HomeWork_M3.Strategy_Chain;

import HomeWork_M3.Strategy_Chain.DiliveryStrategies.DiliveryStrategy;

public class Order {
    private Product product;
    private boolean paid;
    private int quantity;
    private DiliveryStrategy diliveryStrategy;

    public Order(Product product, boolean paid, int quantity, DiliveryStrategy diliveryStrategy) {
        this.product = product;
        this.paid = paid;
        this.quantity = quantity;
        this.diliveryStrategy = diliveryStrategy;
    }

    public Product getProduct() {
        return product;
    }

    public boolean isPaid() {
        return paid;
    }

    public int getQuantity() {
        return quantity;
    }

    public DiliveryStrategy getDiliveryStrategy() {
        return diliveryStrategy;
    }
}
