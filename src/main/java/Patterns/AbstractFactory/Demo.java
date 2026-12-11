package Patterns.AbstractFactory;

import Patterns.AbstractFactory.Factories.ArtDecoFurnitureFactory;
import Patterns.AbstractFactory.Factories.ModernFurnitureFactory;
import Patterns.AbstractFactory.Factories.VictorianFurnitureFactory;

public class Demo {

    protected static Application configurationApplication(Styles style) {
        switch (style) {
            case MODERN: return  new Application(new ModernFurnitureFactory());
            case ART_DECO: return new Application(new ArtDecoFurnitureFactory());
            case VICTORIAN: return new  Application(new VictorianFurnitureFactory());
            default: return null;
        }
    }
}
