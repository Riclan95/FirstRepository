package HomeWork_M5.strategy.sortDecorators;

import HomeWork_M5.model.Book;
import HomeWork_M5.strategy.SortStrategy;
import java.util.ArrayList;
import java.util.List;

public class EvenYearsDecorator extends BaseSortDecorator {
    private List<Integer> evenIndices = new ArrayList<>();
    private List<Book> evenBooks  = new ArrayList<>();

    public EvenYearsDecorator(SortStrategy strategy) {
        super(strategy);
    }

    @Override
    public List<Book> sort(List<Book> books) {
        evenIndices.clear();
        evenBooks.clear();
        fillEvenBooksAndIndices(books);
        evenBooks = strategy.sort(evenBooks);
        return replaceEvenBooks(books);
    }

    private void fillEvenBooksAndIndices(List<Book> books) {
        for (int i = 0; i<books.size();i++) {
            if (books.get(i).getYear() % 2 == 0) {
                evenBooks.add(books.get(i));
                evenIndices.add(i);
            }
        }
    }

    private List<Book> replaceEvenBooks(List<Book> books) {
        for (int i = 0; i < evenBooks.size(); i++) {
            books.set(evenIndices.get(i), evenBooks.get(i));
        }
        return books;
    }
}