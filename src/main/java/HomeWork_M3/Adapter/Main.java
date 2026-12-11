package HomeWork_M3.Adapter;

public class Main {

    public static void main(String[] args) {
        RoundHole hole = new RoundHole(5);
        RoundPeg rpeg = new RoundPeg(5);
        if (hole.fits(rpeg)) {
            System.out.println("Round peg r5 fits round hole r5.");
        }

        SquarePeg speg = new SquarePeg(2);
        SquarePegAdapter spea = new SquarePegAdapter(speg);
        if(hole.fits(spea)){
            System.out.println("Square peg w2 fits round hole r5.");
        }
    }
}
