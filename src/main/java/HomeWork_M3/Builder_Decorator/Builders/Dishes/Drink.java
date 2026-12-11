package HomeWork_M3.Builder_Decorator.Builders.Dishes;

import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.DrinkType;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Size;

public class Drink implements Dish {
    private DrinkType drinkType;
    private Size size;

    public Drink(DrinkType drinkType, Size size) {
        this.drinkType = drinkType;
        this.size = size;
    }

    @Override
    public String toString() {
        return "Drink: " + this.drinkType +
                ", size: " + this.size;
    }
}
