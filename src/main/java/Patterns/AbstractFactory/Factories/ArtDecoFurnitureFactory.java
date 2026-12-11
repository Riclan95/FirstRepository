package Patterns.AbstractFactory.Factories;

import Patterns.AbstractFactory.Chair.ArtDecoChair;
import Patterns.AbstractFactory.Chair.Chair;
import Patterns.AbstractFactory.Sofa.ArtDecoSofa;
import Patterns.AbstractFactory.Sofa.Sofa;
import Patterns.AbstractFactory.Table.ArtDecoTable;
import Patterns.AbstractFactory.Table.Table;

public class ArtDecoFurnitureFactory extends FurnitureFactory {
    @Override
    public Chair createChair() {
        return new ArtDecoChair();
    }

    @Override
    public Sofa createSofa() {
        return new ArtDecoSofa();
    }

    @Override
    public Table createTable() {
        return new ArtDecoTable();
    }
}
