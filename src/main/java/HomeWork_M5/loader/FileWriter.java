package HomeWork_M5.loader;

import HomeWork_M5.model.Book;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;

public class FileWriter {

    private String fileName;

    public FileWriter(String fileName) {
        this.fileName = fileName;
    }

    public void writeToFile(List<Book> books) {
        try(ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(fileName))) {
            objectOutputStream.writeObject(books);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
