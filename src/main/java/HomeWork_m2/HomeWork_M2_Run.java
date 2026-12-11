package HomeWork_m2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HomeWork_M2_Run {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        WriteStudent.write();
        students.addAll(ReadStudent.read());
        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted(Comparator.comparing(Book::getNumPages).thenComparing(Book::getName))
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(System.out::println, () -> System.out.println("Нет книг по заданным требованиям"));
    }
}
