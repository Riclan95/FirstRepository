package Patterns.AbstractFactory;

import Patterns.AbstractFactory.Chair.Chair;
import Patterns.AbstractFactory.Factories.FurnitureFactory;
import Patterns.AbstractFactory.Sofa.Sofa;
import Patterns.AbstractFactory.Table.Table;

public class Application {

    private Chair chair;
    private Table table;
    private Sofa sofa;

    public Application(FurnitureFactory furnitureFactory) {
        this.chair = furnitureFactory.createChair();
        this.table = furnitureFactory.createTable();
        this.sofa = furnitureFactory.createSofa();
    }
}
