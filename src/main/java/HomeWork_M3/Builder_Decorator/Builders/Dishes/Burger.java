package HomeWork_M3.Builder_Decorator.Builders.Dishes;

import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Bun;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Patty;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Sauce;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.Size;

public class Burger implements BurgerInterface {
    private Bun bun;
    private Patty patty;
    private Size size;
    private Sauce sauce;

    public Burger(Bun bun, Patty patty, Size size, Sauce sauce) {
        this.bun = bun;
        this.patty = patty;
        this.size = size;
        this.sauce = sauce;
    }

    @Override
    public String toString() {
        return "Burger: \nBun: " + bun.toString() +
                ", Patty: " + patty.toString() +
                ", Size: " + size.toString() +
                ", Sauce: " + sauce.toString() + ".";
    }
}
