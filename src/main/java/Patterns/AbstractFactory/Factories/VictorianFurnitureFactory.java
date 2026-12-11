package Patterns.AbstractFactory.Factories;

import Patterns.AbstractFactory.Chair.Chair;
import Patterns.AbstractFactory.Chair.VictorianChair;
import Patterns.AbstractFactory.Sofa.Sofa;
import Patterns.AbstractFactory.Sofa.VictorianSofa;
import Patterns.AbstractFactory.Table.Table;
import Patterns.AbstractFactory.Table.VictorianTable;

public class VictorianFurnitureFactory extends FurnitureFactory {
    @Override
    public Chair createChair() {
        return new VictorianChair();
    }

    @Override
    public Sofa createSofa() {
        return new VictorianSofa();
    }

    @Override
    public Table createTable() {
        return new VictorianTable();
    }
}
