package Patterns.Prototype;

import java.util.Objects;

public class Circle extends Shape{
        public int radius;

        public Circle() {
        }

        public Circle(Circle c) {
            super(c);
            if (c != null) {
                this.radius = c.radius;
            }
        }

    @Override
    public Shape clone() {
        return new Circle(this);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Circle)) return false;
        if (!super.equals(o)) return false;
        Circle circle = (Circle) o;
        return radius == circle.radius;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radius);
    }
}
