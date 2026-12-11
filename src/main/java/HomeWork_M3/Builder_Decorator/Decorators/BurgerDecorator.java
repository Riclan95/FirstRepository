package HomeWork_M3.Builder_Decorator.Decorators;

import HomeWork_M3.Builder_Decorator.Builders.Dishes.BurgerInterface;

public class BurgerDecorator implements BurgerInterface {

    private BurgerInterface burger;

    public BurgerDecorator(BurgerInterface burger) {
        this.burger = burger;
    }

    @Override
    public String toString() {
        return burger.toString();
    }
}
