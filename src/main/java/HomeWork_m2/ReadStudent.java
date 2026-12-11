package HomeWork_m2;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ReadStudent {

    public static List<Student> read() {
        List<Student> students = new ArrayList<>();
        try(BufferedReader br = Files.newBufferedReader(Path.of("C:\\Users\\sulto\\IdeaProjects\\FirstRepository\\src\\main\\java\\HomeWork_m2\\students.txt"))) {

            while(br.ready()) {
                String line = br.readLine();
                String[] data = line.split(" ");
                String name = data[0].replaceAll("[^a-zA-Zа-яА-ЯёЁ]", "");
                List<Book> books = new ArrayList<>();
                for (int i = 1; i < data.length; i+=3) {
                    books.add(new Book(data[i].replaceAll("[^a-zA-Zа-яА-яёЁ0-9]", ""),
                            Integer.parseInt(data[i+1].replaceAll("[^0-9]", "")),
                            Integer.parseInt(data[i+2].replaceAll("[^0-9]", ""))));
                }
                students.add(new Student(name, books));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return students;
    }
}
// "C:\\Users\\sulto\\IdeaProjects\\FirstRepository\\src\\main\\java\\HomeWork_m2\\test.bin"