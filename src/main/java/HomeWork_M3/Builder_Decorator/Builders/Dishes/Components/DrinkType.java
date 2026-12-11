package HomeWork_M3.Builder_Decorator.Builders.Dishes.Components;

public enum DrinkType {
    COLA,
    SPRITE,
    FANTA,
    TEA,
    COFFE;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
