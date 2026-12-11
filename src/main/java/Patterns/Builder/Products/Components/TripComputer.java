package Patterns.Builder.Products.Components;

import Patterns.Builder.Products.Car;

public class TripComputer {
    private Car car;

    public void setCar(Car car) {
        this.car = car;
    }

    public void showFuelLevel() {
        System.out.println("Уровень бензина: " + car.getFuel());
    }

    public void showStatus() {
        if (this.car.getEngine().isStarted()) {
            System.out.println("Машина запущена");
        } else {
            System.out.println("Машина выключена");
        }
    }
}
