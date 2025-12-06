package ua.edu.university.bookmanager;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BookView {
    private static final Logger logger = Logger.getLogger(BookView.class.getName());
    private final Scanner scanner = new Scanner(System.in);

    private ResourceBundle messages;
    private final String BUNDLE_BASE_NAME = "location.messages";

    public BookView(Locale locale) {
        setLocale(locale);
    }

    public void setLocale(Locale locale) {
        try {
            this.messages = ResourceBundle.getBundle(BUNDLE_BASE_NAME, locale);
            logger.log(Level.INFO, "Встановлено локаль: {0}", locale);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Помилка завантаження ResourceBundle для локалі: " + locale, e);
            this.messages = ResourceBundle.getBundle(BUNDLE_BASE_NAME, new Locale("uk"));
        }
    }

    public void printMenu() {
        System.out.println("\n===== " + messages.getString("menu.header") + " =====");
        System.out.println("1. " + messages.getString("menu.author"));
        System.out.println("2. " + messages.getString("menu.publisher"));
        System.out.println("3. " + messages.getString("menu.year"));
        System.out.println("4. " + messages.getString("menu.sort"));
        System.out.println("5. " + messages.getString("menu.save"));
        System.out.println("6. " + messages.getString("menu.load"));
        System.out.println("7. " + messages.getString("menu.language"));
        System.out.println("0. " + messages.getString("menu.exit"));
        System.out.print(messages.getString("prompt.choice") + ": ");
    }

    public int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            logger.log(Level.WARNING, "Введено некоректний вибір меню.");
            return -1;
        }
    }

    public String getAuthorInput() {
        System.out.print(messages.getString("prompt.author") + ": ");
        return scanner.nextLine();
    }

    public String getPublisherInput() {
        System.out.print(messages.getString("prompt.publisher") + ": ");
        return scanner.nextLine();
    }

    public int getYearInput() {
        System.out.print(messages.getString("prompt.year") + ": ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            logger.log(Level.WARNING, "Введено некоректний рік.");
            return -1;
        }
    }

    public String getFilePathInput(String actionKey) {
        String action = messages.getString("prompt." + actionKey);
        System.out.print(messages.getString("prompt.choice") + " " + action + " (напр. 'books.dat'): ");
        return scanner.nextLine();
    }

    public void printBooks(List<Book> books) {
        if (books == null || books.isEmpty()) {
            System.out.println(messages.getString("message.not_found"));
            return;
        }
        String header = String.format(messages.getString("message.list_header"), books.size());
        System.out.println("--- " + header + " ---");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void printMessage(String key) {
        System.out.println(messages.getString(key));
    }

    public String getLanguageChoice() {
        System.out.print(messages.getString("prompt.language_choice") + ": ");
        return scanner.nextLine();
    }
}
