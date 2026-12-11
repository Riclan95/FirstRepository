package Patterns.AbstractFactory.Factories;

import Patterns.AbstractFactory.Chair.Chair;
import Patterns.AbstractFactory.Sofa.Sofa;
import Patterns.AbstractFactory.Table.Table;

public abstract class FurnitureFactory {

    public abstract Chair createChair();
    public abstract Sofa createSofa();
    public abstract Table createTable();
}
