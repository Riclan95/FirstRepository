package Patterns.Builder.Products;

import Patterns.Builder.Products.Components.*;

public class Manual {
    private final CarType carType;
    private final int seats;
    private final Engine engine;
    private final Transmission transmission;
    private final TripComputer tripComputer;
    private final GPSNavigator gpsNavigator;

    public Manual(CarType carType, int seats, Engine engine, Transmission transmission, TripComputer tripComputer, GPSNavigator gpsNavigator) {
        this.carType = carType;
        this.seats = seats;
        this.engine = engine;
        this.transmission = transmission;
        this.tripComputer = tripComputer;
        this.gpsNavigator = gpsNavigator;
    }

    public String print() {
        StringBuilder sb = new StringBuilder();
        sb.append("Car Type: " + carType.toString() + "\n");
        sb.append("Seats: " + seats + "\n");
        sb.append("Engine: volume - " + engine.getVolume() + "; mileage - " + engine.getMileage() + "\n");
        sb.append("Transmission: " + transmission.toString() + "\n");
        if (tripComputer != null) {
            sb.append("Trip Computer: " + tripComputer.toString() + "\n");
        } else {
            sb.append("No Trip Computer\n");
        }
        if (gpsNavigator != null) {
            sb.append("GPS Navigator: " + gpsNavigator.toString() + "\n");
        } else  {
            sb.append("No GPS Navigator\n");
        }
        return sb.toString();
    }
}
