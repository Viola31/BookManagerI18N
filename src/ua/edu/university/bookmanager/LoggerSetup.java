package ua.edu.university.bookmanager;

import java.io.IOException;
import java.util.logging.*;

public class LoggerSetup {

    private static final String LOG_FILE = "bookmanager.log";
    private static final Logger rootLogger = Logger.getLogger("");

    public static void setup() {
        for (Handler handler : rootLogger.getHandlers()) {
            rootLogger.removeHandler(handler);
        }

        rootLogger.setUseParentHandlers(false);
        rootLogger.setLevel(Level.ALL);

        try {
            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setFormatter(new SimpleFormatter());
            consoleHandler.setLevel(Level.INFO);

            FileHandler fileHandler = new FileHandler(LOG_FILE, true);
            fileHandler.setFormatter(new SimpleFormatter());
            fileHandler.setLevel(Level.ALL);

            rootLogger.addHandler(consoleHandler);
            rootLogger.addHandler(fileHandler);

            rootLogger.info("Система логування успішно налаштована. Логи зберігаються у файлі: " + LOG_FILE);

        } catch (IOException e) {
            System.err.println("Помилка налаштування логування: " + e.getMessage());
        }
    }
}
