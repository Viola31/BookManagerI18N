package ua.edu.university.bookmanager;

import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LoggerSetup.setup();
        logger.log(Level.INFO, "Запуск програми BookManager.");

        Locale defaultLocale = new Locale("uk");

        BookService model = new BookService();
        BookView view = new BookView(defaultLocale);
        BookController controller = new BookController(model, view);

        controller.run();
        logger.log(Level.INFO, "Завершення програми BookManager.");
    }
}
