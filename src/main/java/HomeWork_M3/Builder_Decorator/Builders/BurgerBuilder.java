package HomeWork_M3.Builder_Decorator.Builders;

import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Bun;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Patty;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Sauce;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Size;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Burger;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Dish;

public class BurgerBuilder extends Builder {
    private Bun bun = Bun.NORMAL;
    private Patty patty = Patty.BEEF;
    private Size size = Size.MEDIUM;
    private Sauce sauce = Sauce.BBQ;

    public BurgerBuilder setBun(Bun bun) {
        this.bun = bun;
        return this;
    }

    public BurgerBuilder setPatty(Patty patty) {
        this.patty = patty;
        return this;
    }

    public BurgerBuilder setSize(Size size) {
        this.size = size;
        return this;
    }

    public BurgerBuilder setSauce(Sauce sauce) {
        this.sauce = sauce;
        return this;
    }

    @Override
    public Burger build() {
        return new Burger(bun, patty, size, sauce);
    }
}
