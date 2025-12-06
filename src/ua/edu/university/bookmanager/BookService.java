package ua.edu.university.bookmanager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class BookService {
    private static final Logger logger = Logger.getLogger(BookService.class.getName());

    private List<Book> books;
    private final DataManager dataManager;
    private final String defaultFilePath = "books.dat";

    public BookService() {
        this.dataManager = new DataManager();
        this.books = dataManager.loadBooks(defaultFilePath);

        if (this.books.isEmpty()) {
            logger.log(Level.WARNING, "Дані з файлу не завантажено. Ініціалізація початкових даних.");
            populateInitialData();
            logger.log(Level.INFO, "Початкові дані успішно завантажено. Кількість книг: {0}", this.books.size());
        } else {
            logger.log(Level.INFO, "Дані успішно завантажено з {0}. Кількість книг: {1}", new Object[]{defaultFilePath, this.books.size()});
        }
    }

    private void populateInitialData() {
        this.books = new ArrayList<>(List.of(
                new Book("Кобзар", "Тарас Шевченко", "Видавництво КСД", 2023, 672, 660.0),
                new Book("Княгиня", "Тарас Шевченко", "Vivat", 2024, 272, 390.0),
                new Book("Захар Беркут", "Іван Франко", "РМ", 2023, 256, 400.0),
                new Book("Тигролови", "Іван Багряний", "РМ", 2023, 416, 400.0),
                new Book("Енеїда", "Іван Котляревський", "Фоліо", 2023, 352, 230.0),
                new Book("Лісова пісня", "Леся Українка", "Фоліо", 2023, 160, 190.0)
        ));
    }

    public void saveBooksToFile(String filePath) {
        dataManager.saveBooks(this.books, filePath);
    }

    public void loadBooksFromFile(String filePath) {
        this.books = dataManager.loadBooks(filePath);
    }

    public List<Book> getAllBooks() {
        logger.log(Level.FINER, "Запит на отримання всіх книг.");
        return new ArrayList<>(books);
    }

    public List<Book> getBooksByAuthor(String author) {
        logger.log(Level.INFO, "Фільтрація книг за автором: {0}", author);
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public List<Book> getBooksByPublisher(String publisher) {
        logger.log(Level.INFO, "Фільтрація книг за видавництвом: {0}", publisher);
        return books.stream()
                .filter(book -> book.getPublisher().equalsIgnoreCase(publisher))
                .collect(Collectors.toList());
    }

    public List<Book> getBooksPublishedAfterYear(int year) {
        logger.log(Level.INFO, "Фільтрація книг, виданих після року: {0}", year);
        return books.stream()
                .filter(book -> book.getYear() > year)
                .collect(Collectors.toList());
    }

    public List<Book> sortBooksByPublisher() {
        logger.log(Level.INFO, "Сортування книг за видавництвом.");
        return books.stream()
                .sorted(new PublisherComparator())
                .collect(Collectors.toList());
    }

    private static class PublisherComparator implements Comparator<Book> {
        @Override
        public int compare(Book o1, Book o2) {
            return o1.getPublisher().compareTo(o2.getPublisher());
        }
    }
}
