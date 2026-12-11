package HomeWork_M3.Builder_Decorator.Builders.Dishes.Components;

public enum Size {
    LOW,
    MEDIUM,
    HIGH;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
