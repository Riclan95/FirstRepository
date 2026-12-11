package Patterns.Builder.Builders;

import Patterns.Builder.Products.Components.*;

public abstract class Builder {
    public abstract void setCarType(CarType carType);
    public abstract void setSeats(int seats);
    public abstract void setEngine(Engine engine);
    public abstract void setTransmission(Transmission transmission);
    public abstract void setTripComputer(TripComputer tripComputer);
    public abstract void setGPSNavigator(GPSNavigator gpsNavigator);
}
