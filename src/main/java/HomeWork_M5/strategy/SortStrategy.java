package HomeWork_M5.strategy;


import HomeWork_M5.model.Book;
import java.util.List;

public interface SortStrategy {
    List<Book> sort(List<Book> books);
}
