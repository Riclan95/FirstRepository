package HomeWork_M3.Builder_Decorator.Builders.Dishes.Components;

public enum Sauce {
    BBQ,
    KETCHUP,
    MAYONNAISE,
    GARLIC;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
