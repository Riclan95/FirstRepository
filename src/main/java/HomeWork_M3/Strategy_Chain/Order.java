package HomeWork_M3.Strategy_Chain;

import HomeWork_M3.Strategy_Chain.DeliveryStrategies.DeliveryStrategy;
import HomeWork_M3.Strategy_Chain.DeliveryStrategies.PickUp;

public class Order {
    private Product product;
    private boolean paid;
    private int quantity;
    private DeliveryStrategy deliveryStrategy;

    private Order(Product product, boolean paid, int quantity, DeliveryStrategy deliveryStrategy) {
        this.product = product;
        this.paid = paid;
        this.quantity = quantity;
        this.deliveryStrategy = deliveryStrategy;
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

    public DeliveryStrategy getDeliveryStrategy() {
        return deliveryStrategy;
    }

    public static class OrderBuilder {
        private Product product;
        private boolean paid = false;
        private int quantity = 1;
        private DeliveryStrategy deliveryStrategy = new PickUp();

        public OrderBuilder(Product product) {
            this.product = product;
        }

        public OrderBuilder paid(boolean paid) {
            this.paid = paid;
            return this;
        }

        public OrderBuilder quantity(int quantity) {
            if (quantity < 0) {
                throw new IllegalArgumentException("Количество покупаемого товара не может быть отрицательным");
            } else {
                this.quantity = quantity;
            }
            return this;
        }

        public OrderBuilder deliveryStrategy(DeliveryStrategy deliveryStrategy) {
            this.deliveryStrategy = deliveryStrategy;
            return this;
        }

        public Order build() {
            return new Order(product, paid, quantity, deliveryStrategy);
        }
    }
}
