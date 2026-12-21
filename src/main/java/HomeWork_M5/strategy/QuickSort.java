package HomeWork_M5.strategy;


import HomeWork_M5.model.Book;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class QuickSort implements SortStrategy {

    private Comparator<Book> comparator;

    public QuickSort(Comparator<Book> comparator) {
        this.comparator = comparator;
    }

    @Override
    public List<Book> sort(List<Book> books) {
        if (books == null) {
            throw new IllegalArgumentException("Список книг не может быть пустым");
        }
        if (books.size() < 2) {
            return books;
        }
        Book pivot = books.get(0);
        List<Book> less = new ArrayList<>();
        List<Book> greater = new ArrayList<>();
        for (int i = 1; i < books.size(); i++) {
            if (comparator.compare(pivot, books.get(i)) >= 0) {
                less.add(books.get(i));
            } else {
                greater.add(books.get(i));
            }
        }
        List<Book> sortedBooks = new ArrayList<>(books.size());
        sortedBooks.addAll(sort(less));
        sortedBooks.add(pivot);
        sortedBooks.addAll(sort(greater));
        return sortedBooks;
    }
}
