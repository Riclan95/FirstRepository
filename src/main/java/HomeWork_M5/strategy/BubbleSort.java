package HomeWork_M5.strategy;

import HomeWork_M5.model.Book;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BubbleSort implements SortStrategy {
    private Comparator<Book> comparator;

    public BubbleSort(Comparator<Book> comparator) {
        this.comparator = comparator;
    }

    @Override
    public List<Book> sort(List<Book> books) {
        if (books == null) {
            throw new IllegalArgumentException("Список книг не может быть пустым");
        }
        List<Book> sortedBooks = new ArrayList<>(books);
        if (sortedBooks.size() < 2) {
            return sortedBooks;
        }
        int size = sortedBooks.size();
        for (int i = 0; i < size - 1; i++) {
            for (int j = 1; j < size - i; j++) {
                if (comparator.compare(sortedBooks.get(j - 1), sortedBooks.get(j)) > 0) {
                    Book temp = sortedBooks.get(j - 1);
                    sortedBooks.set(j - 1, sortedBooks.get(j));
                    sortedBooks.set(j, temp);
                }
            }
        }
        return sortedBooks;
    }
}