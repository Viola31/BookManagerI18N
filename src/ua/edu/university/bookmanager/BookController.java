package ua.edu.university.bookmanager;

import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BookController {
    private static final Logger logger = Logger.getLogger(BookController.class.getName());

    private final BookService model;
    private final BookView view;

    public BookController(BookService model, BookView view) {
        this.model = model;
        this.view = view;
        logger.log(Level.CONFIG, "Контролер ініціалізовано.");
    }

    private void changeLanguage() {
        String lang = view.getLanguageChoice().toLowerCase();
        Locale newLocale;

        if (lang.equals("en")) {
            newLocale = new Locale("en");
        } else if (lang.equals("uk")) {
            newLocale = new Locale("uk");
        } else {
            logger.log(Level.WARNING, "Обрано непідтримувану мову: {0}", lang);
            view.printMessage("message.wrong_choice");
            return;
        }

        view.setLocale(newLocale);
        logger.log(Level.INFO, "Мову інтерфейсу змінено на: {0}", newLocale);
    }

    public void run() {
        logger.log(Level.INFO, "Запуск головного циклу програми.");
        view.printMessage("message.start_array");
        view.printBooks(model.getAllBooks());

        boolean running = true;
        while (running) {
            view.printMenu();
            int choice = view.getUserChoice();
            logger.log(Level.FINE, "Користувач обрав опцію: {0}", choice);

            switch (choice) {
                case 1:
                    String author = view.getAuthorInput();
                    view.printBooks(model.getBooksByAuthor(author));
                    break;
                case 2:
                    String publisher = view.getPublisherInput();
                    view.printBooks(model.getBooksByPublisher(publisher));
                    break;
                case 3:
                    int year = view.getYearInput();
                    if (year != -1) {
                        view.printBooks(model.getBooksPublishedAfterYear(year));
                    } else {
                        view.printMessage("message.incorrect_year");
                    }
                    break;
                case 4:
                    view.printMessage("message.books_sorted");
                    view.printBooks(model.sortBooksByPublisher());
                    break;

                case 5: {
                    String filePath = view.getFilePathInput("file_save");
                    model.saveBooksToFile(filePath);
                    break;
                }
                case 6: {
                    String filePath = view.getFilePathInput("file_load");
                    model.loadBooksFromFile(filePath);
                    view.printMessage("message.loading_data");
                    view.printBooks(model.getAllBooks());
                    break;
                }

                case 7:
                    changeLanguage();
                    break;

                case 0:
                    running = false;
                    logger.log(Level.INFO, "Користувач обрав вихід. Зупинка циклу.");
                    view.printMessage("message.exit");
                    break;
                default:
                    logger.log(Level.WARNING, "Введено невірний вибір меню: {0}", choice);
                    view.printMessage("message.wrong_choice");
                    break;
            }
        }
    }
}
