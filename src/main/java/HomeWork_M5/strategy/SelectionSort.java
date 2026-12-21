package HomeWork_M5.strategy;


import HomeWork_M5.model.Book;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SelectionSort implements SortStrategy {
    private Comparator<Book> comparator;

    public SelectionSort(Comparator<Book> comparator) {
        this.comparator = comparator;
    }

    @Override
    public List<Book> sort(List<Book> books) {
        if (books == null) {
            throw new IllegalArgumentException("Список книг не может быть пустым");
        }
        List<Book> sortedBooks = new ArrayList<>();
        if (books.isEmpty()) {
            return sortedBooks;   // новый пустой список
        }

        while (!books.isEmpty()) {
            int indexMin = findMinIndex(books);
            sortedBooks.add(books.remove(indexMin));
        }
        return sortedBooks;
    }

    private int findMinIndex(List<Book> books) {
        int index = 0;
        for (int i = 1; i < books.size(); i++) {
            if (comparator.compare(books.get(i), books.get(index)) < 0) {
                index = i;
            }
        }
        return index;
    }
}
