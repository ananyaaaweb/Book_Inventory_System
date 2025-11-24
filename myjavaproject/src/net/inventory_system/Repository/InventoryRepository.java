package inventory_system.repository;

import inventory_system.model.Book;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles the data access and persistence layer (I/O operations).
 * Manages saving and loading the list of Books to a file using serialization.
 */
public class InventoryRepository {

    private static final String DATA_FILE = "book_inventory.dat";

    /**
     * Loads the list of books from the serialized data file.
     * @return A List of Book objects, or an empty list if loading fails.
     */
    @SuppressWarnings("unchecked")
    public List<Book> loadInventory() {
        File file = new File(DATA_FILE);
        if (file.exists() && file.length() > 0) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (List<Book>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading inventory file. Starting fresh. Error: " + e.getMessage());
                return new ArrayList<>();
            }
        } else {
            System.out.println("No existing inventory file found. Starting with an empty inventory.");
            return new ArrayList<>();
        }
    }

    /**
     * Saves the current list of books to the data file.
     * This is called after every CRUD operation (C, U, D).
     * @param books The current list of books in the system.
     */
    public void saveInventory(List<Book> books) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.err.println("CRITICAL ERROR: Failed to save inventory data. Changes may be lost.");
            e.printStackTrace();
        }
    }
}