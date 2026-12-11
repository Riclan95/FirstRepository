package HomeWork_M3.Builder_Decorator.Builders.Dishes.Components;

public enum Patty {
    BEEF,
    CHICKEN,
    PORK,
    FISH;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
