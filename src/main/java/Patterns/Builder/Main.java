package Patterns.Builder;

import Patterns.Builder.Builders.CarBuilder;
import Patterns.Builder.Builders.ManualBuilder;
import Patterns.Builder.Products.Car;
import Patterns.Builder.Products.Manual;

public class Main {
    public static void main(String[] args) {
        Director director = new Director();
        CarBuilder carBuilder = new CarBuilder();
        ManualBuilder manualBuilder = new ManualBuilder();

        director.constructCityCar(carBuilder);
        director.constructCityCar(manualBuilder);

        Car car = carBuilder.getResult();
        Manual manual = manualBuilder.getResult();

        System.out.println(car.getEngine().getMileage());
        car.getEngine().go(100);
        car.getEngine().on();
        car.getEngine().go(100);
        System.out.println(car.getEngine().getMileage());
        System.out.println(manual.print());
    }
}
