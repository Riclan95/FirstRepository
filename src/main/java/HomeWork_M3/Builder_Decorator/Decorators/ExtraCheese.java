package HomeWork_M3.Builder_Decorator.Decorators;

import HomeWork_M3.Builder_Decorator.Builders.Dishes.BurgerInterface;

public class ExtraCheese extends BurgerDecorator {

    public ExtraCheese(BurgerInterface burger) {
        super(burger);
    }
    @Override
    public String toString() {
        return super.toString() + " extra cheese";
    }
}
