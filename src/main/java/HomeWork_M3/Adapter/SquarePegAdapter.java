package HomeWork_M3.Adapter;

public class SquarePegAdapter extends RoundPeg {
    private SquarePeg squarePeg;

    public SquarePegAdapter(SquarePeg squarePeg) {
        this.squarePeg = squarePeg;
    }

    @Override
    public double getRadius() {
        return (Math.sqrt((Math.pow(squarePeg.getWidth(), 2)*2)))/2;
    }
}
