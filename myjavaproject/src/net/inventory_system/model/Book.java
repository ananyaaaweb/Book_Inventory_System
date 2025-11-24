package inventory_system.model;

import java.io.Serializable;

/**
 * Represents a single Book entity in the inventory.
 * Implements Serializable for saving the object state to a file.
 */
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id; // Unique identifier
    private String title;
    private String author;
    private String isbn; // Used as an additional unique identifier
    private int quantity;

    public Book(int id, String title, String author, String isbn, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.quantity = quantity;
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getQuantity() { return quantity; }

    // --- Setters (Used for Update operation) ---
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    /**
     * Nicely formatted output for the CLI 'Read' operation.
     */
    @Override
    public String toString() {
        return String.format("ID: %d | Title: %s | Author: %s | ISBN: %s | Qty: %d",
                id, title, author, isbn, quantity);
    }
}