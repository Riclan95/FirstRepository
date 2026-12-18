package HomeWork_M5.loader;

import HomeWork_M5.model.Book;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class ManualInputLoader {
    private List<Book> books =  new ArrayList<Book>();
    private Book.BookBuilder bookBuilder =  new Book.BookBuilder();

    public void collectBooks(int count) {

        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in))) {
            for (int i = 0; i < count; i++) {
                System.out.println("Введите через запятую наименование книги, имя автора и год выпуска");
                String[] bookData = bufferedReader.readLine().split(",");
                if (!arrayLengthValidation(bookData) ) {
                    i--;
                    continue;
                }
                try {
                    books.add(bookBuilder.title(bookData[0].trim())
                            .author(bookData[1].trim())
                            .year(Integer.parseInt(bookData[2].trim())).build());
                    System.out.printf("Книга %d успешно добавлена", i+1);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage() + "\nПожалуйста повторите");
                    i--;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean arrayLengthValidation(String[] bookData) {
        if (bookData.length < 3) {
            System.out.println("Указано слишком мало данных, возможно вы забыли запятую, пожалуйста повторите");
            return false;
        } else if (bookData.length > 3) {
            System.out.println("Указано слишком много данных, возможно выставлена лишняя запятая, пожалуйста повторите");
            return false;
        }
        return true;
    }

    public List<Book> getBooks() {
        return books;
    }
}
