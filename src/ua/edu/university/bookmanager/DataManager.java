package ua.edu.university.bookmanager;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DataManager {
    private static final Logger logger = Logger.getLogger(DataManager.class.getName());

    public void saveBooks(List<Book> books, String filePath) {
        logger.log(Level.FINE, "Спроба зберегти {0} книг у файл: {1}", new Object[]{books.size(), filePath});
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(books);
            logger.log(Level.INFO, "Дані успішно збережено у файл: {0}", filePath);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Критична помилка збереження даних у файл " + filePath, e);
            System.err.println("Помилка збереження даних: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<Book> loadBooks(String filePath) {
        logger.log(Level.FINE, "Спроба завантажити дані з файлу: {0}", filePath);
        File file = new File(filePath);
        if (!file.exists()) {
            logger.log(Level.WARNING, "Файл {0} не знайдено. Повертаю порожній список.", filePath);
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            List<Book> books = (List<Book>) ois.readObject();
            logger.log(Level.INFO, "Успішно завантажено {0} книг з файлу {1}", new Object[]{books.size(), filePath});
            return books;
        } catch (IOException | ClassNotFoundException e) {
            logger.log(Level.SEVERE, "Критична помилка завантаження даних з файлу " + filePath, e);
            System.err.println("Помилка завантаження даних: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
