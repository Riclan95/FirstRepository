package Patterns.Prototype;

import java.util.Objects;

public abstract class Shape implements Cloneable {
    public int x;
    public int y;
    public String color;

    public Shape(){
    }

    public Shape(Shape shape){
        if (shape == null){
            throw new NullPointerException();
        }
        this.x = shape.x;
        this.y = shape.y;
        this.color = shape.color;
    }

    public abstract Shape clone();

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Shape)) return false;
        Shape shape = (Shape) o;
        return x == shape.x && y == shape.y && Objects.equals(color, shape.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, color);
    }
}
