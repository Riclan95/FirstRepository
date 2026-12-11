package HomeWork_M3.Builder_Decorator;

import HomeWork_M3.Builder_Decorator.Builders.Dishes.Dish;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Dish> dishes = new ArrayList<>();

    public void addDish(Dish dish) {
        dishes.add(dish);
    }

    public List<Dish> getDishes() {
        return dishes;
    }

    @Override
    public String toString() {
        String result = "";
            for (Dish dish : dishes) {
                result += dish.toString() + "\n";
            }
            return result;
    }
}
