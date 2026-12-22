package HomeWork_M5.strategy.sortDecorators;

import HomeWork_M5.strategy.SortStrategy;

public abstract class BaseSortDecorator implements SortStrategy {
    protected SortStrategy strategy;

    public BaseSortDecorator(SortStrategy strategy) {
        this.strategy = strategy;
    }
}
