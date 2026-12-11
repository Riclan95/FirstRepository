package HomeWork_m2;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class WriteStudent {

    public static void write() {

        try(BufferedWriter writer = Files.newBufferedWriter(Path.of("C:\\Users\\sulto\\IdeaProjects\\FirstRepository\\src\\main\\java\\HomeWork_m2\\students.txt"))){
            List<Student> students = new ArrayList<>(createStudents());
            for (Student s : students) {
                writer.write(s.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Student> createStudents() {
        List<Student> students = new ArrayList<>();
        List<Book> books = new ArrayList<>();
        books.add(new Book("book1", 1900, 300));
        books.add(new Book("book2", 1950, 500));
        books.add(new Book("COPY16", 2001, 150));
        books.add(new Book("book4", 1980, 600));
        books.add(new Book("book5", 1990, 400));
        students.add(new Student("Alex", books));
        books.clear();
        books.add(new Book("book6", 1991, 700));
        books.add(new Book("book7", 1992, 750));
        books.add(new Book("COPY25", 2010, 550));
        books.add(new Book("book9", 1994, 300));
        books.add(new Book("book10", 1995, 450));
        students.add(new Student("Daniel", books));
        books.clear();
        books.add(new Book("book11", 1996, 750));
        books.add(new Book("book12", 1997, 650));
        books.add(new Book("book13", 1998, 300));
        books.add(new Book("COPY16", 2001, 150));
        books.add(new Book("book15", 2000, 500));
        students.add(new Student("Bob", books));
        books.clear();
        books.add(new Book("COPY16", 2001, 150));
        books.add(new Book("book17", 2002, 600));
        books.add(new Book("book18", 2003, 300));
        books.add(new Book("COPY25", 2010, 550));
        books.add(new Book("book20", 2005, 250));
        students.add(new Student("Peter", books));
        books.clear();
        books.add(new Book("book21", 2006, 100));
        books.add(new Book("COPY16", 2001, 150));
        books.add(new Book("book23", 2008, 450));
        books.add(new Book("book24", 2009, 350));
        books.add(new Book("COPY25", 2010, 550));
        students.add(new Student("Sam", books));
        return students;
    }
}

// "C:\\Users\\sulto\\IdeaProjects\\FirstRepository\\src\\main\\java\\HomeWork_m2\\test.bin"
