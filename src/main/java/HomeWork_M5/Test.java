package HomeWork_M5;

import HomeWork_M5.loader.FileLoader;
import HomeWork_M5.loader.FileWriter;
import HomeWork_M5.loader.ManualInputLoader;
import HomeWork_M5.loader.RandomLoader;
import HomeWork_M5.model.Book;
import HomeWork_M5.strategy.BubbleSort;
import HomeWork_M5.strategy.QuickSort;
import HomeWork_M5.strategy.SelectionSort;
import HomeWork_M5.strategy.comparator.ComparatorByYear;
import HomeWork_M5.strategy.sortDecorators.BaseSortDecorator;
import HomeWork_M5.strategy.sortDecorators.EvenYearsDecorator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Test {

    public static void main(String[] args) {
/*        ManualInputLoader manualInputLoader = new ManualInputLoader();
        manualInputLoader.collectBooks(1);
        List<Book> books = manualInputLoader.getBooks();
        System.out.println(books);*/

/*        List<Book> books = new RandomLoader().getRandomBooks(10);
        for (Book book : books) {
            System.out.println(book);
        }
        FileWriter fw = new FileWriter("C:\\Users\\sulto\\IdeaProjects\\FirstRepository\\src\\main\\java\\HomeWork_M5\\books.xml");
        fw.writeToFile(books);*/

        FileLoader fileLoader = new FileLoader("C:\\Users\\sulto\\IdeaProjects\\FirstRepository\\src\\main\\java\\HomeWork_M5\\books.xml");
        List<Book> books = fileLoader.loadBooks();
        System.out.println("Not sorted list:");
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("Sorted by year list:");
        Comparator<Book> comparator = new ComparatorByYear();
        BaseSortDecorator sortDecorator = new EvenYearsDecorator(new BubbleSort(comparator));
        books = sortDecorator.sort(books);
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
