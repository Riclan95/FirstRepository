package Patterns.AbstractFactory.Factories;

import Patterns.AbstractFactory.Chair.Chair;
import Patterns.AbstractFactory.Chair.ModernChair;
import Patterns.AbstractFactory.Sofa.ModernSofa;
import Patterns.AbstractFactory.Sofa.Sofa;
import Patterns.AbstractFactory.Table.ModernTable;
import Patterns.AbstractFactory.Table.Table;

public class ModernFurnitureFactory extends FurnitureFactory {
    @Override
    public Chair createChair() {
        return new ModernChair();
    }

    @Override
    public Sofa createSofa() {
        return new ModernSofa();
    }

    @Override
    public Table createTable() {
        return new ModernTable();
    }
}
