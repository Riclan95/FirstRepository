package HomeWork_M3.Builder_Decorator.Builders;

import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.DrinkType;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Size;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Dish;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Drink;

public class DrinkBuilder extends Builder{
    private DrinkType drinkType;
    private Size size;

    public DrinkBuilder setDrinkType(DrinkType drinkType) {
        this.drinkType = drinkType;
        return this;
    }

    public DrinkBuilder setSize(Size size) {
        this.size = size;
        return this;
    }

    @Override
    public Drink build() {
        return new Drink(drinkType, size);
    }
}
