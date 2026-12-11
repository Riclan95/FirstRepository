package HomeWork_M3.Builder_Decorator;


import HomeWork_M3.Builder_Decorator.Builders.BurgerBuilder;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Burger;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Components.*;
import HomeWork_M3.Builder_Decorator.Builders.Dishes.Drink;
import HomeWork_M3.Builder_Decorator.Builders.DrinkBuilder;
import HomeWork_M3.Builder_Decorator.Decorators.Bacon;
import HomeWork_M3.Builder_Decorator.Decorators.BurgerDecorator;
import HomeWork_M3.Builder_Decorator.Decorators.ExtraCheese;

public class Mian {

    public static void main(String[] args) {
        Order order = new Order();

        BurgerBuilder burgerBuilder = new BurgerBuilder();
        burgerBuilder.setBun(Bun.NORMAL)
                .setPatty(Patty.BEEF)
                .setSauce(Sauce.GARLIC)
                .setSize(Size.HIGH);
        Burger burger = burgerBuilder.build();
        BurgerDecorator burgerDecorator = new ExtraCheese(new Bacon(burger));

        order.addDish(burgerDecorator);

        DrinkBuilder drinkBuilder = new DrinkBuilder();
        drinkBuilder.setDrinkType(DrinkType.COLA)
                .setSize(Size.MEDIUM);
        Drink drink = drinkBuilder.build();
        order.addDish(drink);

        System.out.println(order);
    }
}
