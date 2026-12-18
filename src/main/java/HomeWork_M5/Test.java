package HomeWork_M5;

import HomeWork_M5.loader.FileWriter;
import HomeWork_M5.loader.ManualInputLoader;
import HomeWork_M5.loader.RandomLoader;
import HomeWork_M5.model.Book;

import java.util.ArrayList;
import java.util.List;

public class Test {

    public static void main(String[] args) {
        ManualInputLoader manualInputLoader = new ManualInputLoader();
        manualInputLoader.collectBooks(1);
        List<Book> books = manualInputLoader.getBooks();
        System.out.println(books);

/*        List<Book> books = new RandomLoader().getRandomBooks(10);
        for (Book book : books) {
            System.out.println(book);
        }
        FileWriter fw = new FileWriter("C:\\Users\\sulto\\IdeaProjects\\FirstRepository\\src\\main\\java\\HomeWork_M5\\books.xml");
        fw.writeToFile(books);*/
    }
}
