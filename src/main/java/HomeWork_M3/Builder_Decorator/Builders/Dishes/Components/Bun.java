package HomeWork_M3.Builder_Decorator.Builders.Dishes.Components;

public enum Bun {
    NORMAL,
    BRIOCHE,
    GLUTEN_FREE;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
