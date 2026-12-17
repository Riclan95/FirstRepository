package HomeWork_M5.loader;

import HomeWork_M5.model.Book;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RandomLoader {
    private Book.BookBuilder bookBuilder =  new Book.BookBuilder();
    List<String> authors = new ArrayList<>(Arrays.asList(
            "John Hartwell",
            "Иван Соколов",
            "Emily Blackwood",
            "Мария Ветрова",
            "Daniel Frost",
            "Алексей Зорин",
            "Sophie Langley",
            "Елена Мирная",
            "Michael Grayson",
            "Дмитрий Орлов",
            "Olivia Stanton",
            "Анна Снегина",
            "Robert Kingsley",
            "Сергей Волков",
            "Charlotte Bennett",
            "Ольга Лебедева",
            "Thomas Wilder",
            "Павел Крылов",
            "Isabella Moore",
            "Наталья Соловьёва",
            "James Ashford",
            "Виктор Громов",
            "Amelia Crowne",
            "Татьяна Ветрова",
            "Henry Blackstone",
            "Михаил Зимин",
            "Grace Holloway",
            "Ирина Лазурная",
            "William Redfield",
            "Андрей Белов",
            "Victoria Sinclair",
            "Ксения Морозова",
            "Arthur Pemberton",
            "Григорий Светлов",
            "Lucy Fairchild",
            "Вера Полякова",
            "Edward Thornton",
            "Николай Романов",
            "Hannah Silverwood",
            "Алиса Дуброва",
            "George Lancaster",
            "Фёдор Кузнецов",
            "Eleanor Whitmore",
            "Полина Орлова",
            "Samuel Kingsford",
            "Роман Васильев",
            "Clara Montgomery",
            "Лидия Смирнова",
            "Nathaniel Brooks",
            "Екатерина Волкова"
    ));
    List<String> titles = new ArrayList<>(Arrays.asList(
            "The Silent Kingdom",
            "Тихий Замок",
            "Shadows of the Forgotten",
            "Забытые Тени",
            "The Last Letter",
            "Последнее Письмо",
            "Crimson River",
            "Багровая Река",
            "Whispers in the Dark",
            "Шёпот во Тьме",
            "The Golden Path",
            "Золотой Путь",
            "Frozen Memory",
            "Ледяная Память",
            "The Broken Mirror",
            "Разбитое Зеркало",
            "Eternal Storm",
            "Вечный Шторм",
            "The Hidden Garden",
            "Скрытый Сад",
            "Lost in the Ocean",
            "Потерянный в Океане",
            "The Burning City",
            "Горящий Город",
            "Distant Star",
            "Далёкая Звезда",
            "The Shattered Dream",
            "Разрушенный Сон",
            "Endless Forest",
            "Бесконечный Лес",
            "The Lonely Bridge",
            "Одинокий Мост",
            "Fading Flame",
            "Угасающее Пламя",
            "The Secret Song",
            "Тайная Песня",
            "Wild Shadow",
            "Дикая Тень",
            "The Forgotten City",
            "Забытый Город",
            "Midnight Whisper",
            "Полночный Шёпот",
            "The Glass Tower",
            "Стеклянная Башня",
            "Northern Lights",
            "Северное Сияние",
            "The Paper Moon",
            "Бумажная Луна",
            "Silver Rain",
            "Серебряный Дождь",
            "The Sleeping Volcano"
    ));

    public List<Book> getRandomBooks(int count) {
        List<Book> books = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            books.add(createRandomBook());
        }
        return books;
    }

    private Book createRandomBook() {
       return bookBuilder.author(authors.get((int)(Math.random() * 50)))
                .title(titles.get((int)(Math.random() * 50)))
                .year((int)(Math.random() * LocalDate.now().getYear()))
                .build();
    }
}
