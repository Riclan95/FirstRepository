package HomeWork_m2;

import java.util.Objects;

public class Book {
    private String name;
    private int year;
    private int numPages;

    public Book(String name, int year, int numPages) {
        this.name = name;
        this.year = year;
        this.numPages = numPages;
    }

    @Override
    public String toString() {
        return name + " " + year + " " + numPages;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return year == book.year && numPages == book.numPages && Objects.equals(name, book.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, year, numPages);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getNumPages() {
        return numPages;
    }

    public void setNumPages(int numPages) {
        this.numPages = numPages;
    }
}
