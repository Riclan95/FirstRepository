package Patterns.Builder.Products.Components;

public class GPSNavigator {
    private String route;

    public GPSNavigator() {
        this.route = "адрес";
    }

    public GPSNavigator(String manualRoute) {
        this.route = manualRoute;
    }

    public String getRoute() {
        return route;
    }
}
