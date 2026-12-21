package HomeWork_M5.strategy.comparator;

import java.util.Comparator;
import HomeWork_M5.model.Book;

public class ComparatorByYear implements Comparator<Book> {
    @Override
    public int compare(Book o1, Book o2) {
        return o1.getYear() - o2.getYear();
    }
}
