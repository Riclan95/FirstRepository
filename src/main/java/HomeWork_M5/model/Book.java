package HomeWork_M5.model;

import java.io.Serializable;

public class Book implements Serializable {
    private String title;
    private String author;
    private int age;

    private Book(String title, String author, int age) {
        this.title = title;
        this.author = author;
        this.age = age;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getAge() {
        return age;
    }

    public static class BookBuilder {
        private String title = "Untitled";
        private String author = "Unknown author";
        private int age = 0;

        public BookBuilder title(String title) {
            this.title = title;
            return this;
        }

        public BookBuilder author(String author) {
            this.author = author;
            return this;
        }

        public BookBuilder age(int age) {
            this.age = age;
            return this;
        }

        public Book build() {
            return new Book(title, author, age);
        }
    }
}
