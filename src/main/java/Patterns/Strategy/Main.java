package Patterns.Strategy;

import Patterns.Strategy.Strategies.Strategy;
import Patterns.Strategy.Strategies.StrategyAdd;
import Patterns.Strategy.Strategies.StrategyMultiply;
import Patterns.Strategy.Strategies.StrategySubstract;

public class Main {

    public static void main(String[] args) {
        Strategy add = new StrategyAdd();
        Strategy substract = new StrategySubstract();
        Strategy multiply = new StrategyMultiply();

        int a = 6, b = 8;

        Context context = new Context(add);
        System.out.println("Сложение " + a + " + " + b + " = " + context.execute(a, b));

        context.setStrategy(substract);
        System.out.println("Вычитание " + a + " - " + b + " = " + context.execute(a, b));

        context.setStrategy(multiply);
        System.out.println("Умножение " + a + " * " + b + " = " + context.execute(a, b));
    }
}
