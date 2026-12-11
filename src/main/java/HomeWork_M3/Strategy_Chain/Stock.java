package HomeWork_M3.Strategy_Chain;

import java.util.HashMap;
import java.util.Map;

public class Stock {
    private static final Map<Product, Integer> PRODUCTS = new HashMap<>();

    static {
        PRODUCTS.put(new Product(1,"Table"), 10);
        PRODUCTS.put(new Product(2,"Chair"), 5);
        PRODUCTS.put(new Product(3,"Sofa"), 7);
        PRODUCTS.put(new Product(4,"Bed"), 3);
        PRODUCTS.put(new Product(5,"Lamp"), 15);
    }

    public static void addProduct(Product product, int quantity) {
        if (PRODUCTS.containsKey(product)) {
            PRODUCTS.put(product, PRODUCTS.get(product) + quantity);
        } else  {
            PRODUCTS.put(product, quantity);
        }
    }

    public static boolean getProduct(Product product, int quantity) {
        if (PRODUCTS.containsKey(product) && PRODUCTS.get(product) >= quantity) {
            PRODUCTS.put(product, PRODUCTS.get(product) - quantity);
            return true;
        } else   {
            return false;
        }
    }

    public static boolean productExists(Product product, int quantity) {
        return PRODUCTS.containsKey(product) && PRODUCTS.get(product) >= quantity;
    }
}
