package HomeWork_M3.Builder_Decorator.Decorators;

import HomeWork_M3.Builder_Decorator.Builders.Dishes.BurgerInterface;

public class Bacon extends BurgerDecorator {
    public Bacon(BurgerInterface  burger) {
        super(burger);
    }

    @Override
    public String toString() {
        return super.toString() + " added Bacon";
    }
}
